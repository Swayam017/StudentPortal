package com.becoder.controller;

import org.springframework.web.bind.annotation.*;

import com.becoder.model.Attendance;
import com.becoder.model.CourseProgress;
import com.becoder.model.StudySession;
import com.becoder.repository.AttendanceRepository;
import com.becoder.repository.ClassScheduleRepository;
import com.becoder.repository.CourseProgressRepository;
import com.becoder.repository.StudentRepository;
import com.becoder.repository.StudySessionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.time.*;
import java.util.Map;

@RestController
@RequestMapping("/api/study")
public class StudyController {

  @Autowired private StudentRepository studentRepo;
  @Autowired private StudySessionRepository sessionRepo;
  @Autowired private AttendanceRepository attendanceRepo;
  @Autowired private CourseProgressRepository courseRepo;
  @Autowired private ClassScheduleRepository scheduleRepo;

  // Mark attendance for today (or auto when class opened)
  @PostMapping("/{studentId}/attendance")
  public ResponseEntity<?> markAttendance(@PathVariable Long studentId) {
    var s = studentRepo.findById(studentId).orElseThrow();
    LocalDate today = LocalDate.now();
    if(attendanceRepo.findByStudentIdAndDate(studentId,today).isPresent()) {
      return ResponseEntity.ok(Map.of("message","already marked"));
    }
    Attendance a = new Attendance();
    a.setStudent(s); a.setDate(today); a.setPresent(true);
    attendanceRepo.save(a);
    return ResponseEntity.ok(Map.of("message","marked"));
  }

  // Create session (start)
  @PostMapping("/{studentId}/session/start")
  public ResponseEntity<?> startSession(@PathVariable Long studentId) {
    var s = studentRepo.findById(studentId).orElseThrow();
    StudySession session = new StudySession();
    session.setStudent(s);
    session.setStartTime(LocalDateTime.now());
    sessionRepo.save(session);
    return ResponseEntity.ok(Map.of("sessionId", session.getId()));
  }

  // Stop session (end)
  @PostMapping("/{studentId}/session/{sessionId}/stop")
  public ResponseEntity<?> stopSession(@PathVariable Long studentId, @PathVariable Long sessionId) {
    var session = sessionRepo.findById(sessionId).orElseThrow();
    session.setEndTime(LocalDateTime.now());
    long minutes = Duration.between(session.getStartTime(), session.getEndTime()).toMinutes();
    session.setDurationMinutes(minutes);
    sessionRepo.save(session);
    return ResponseEntity.ok(Map.of("durationMinutes", minutes));
  }

  // Update progress (e.g., when lesson finished)
  @PostMapping("/{studentId}/course/progress")
  public ResponseEntity<?> updateCourseProgress(@PathVariable Long studentId, @RequestBody Map<String,Object> payload) {
    String courseName = (String) payload.get("courseName");
    Integer progress = (Integer) payload.get("progress"); // new % or delta
    var s = studentRepo.findById(studentId).orElseThrow();
    var list = courseRepo.findByStudentId(studentId);
    CourseProgress cp = list.stream().filter(c->c.getCourseName().equals(courseName)).findFirst().orElse(null);
    if(cp==null) { cp = new CourseProgress(); cp.setCourseName(courseName); cp.setStudent(s); cp.setProgress(progress); cp.setCompleted(progress>=100); }
    else { cp.setProgress(progress); cp.setCompleted(progress>=100); }
    courseRepo.save(cp);
    return ResponseEntity.ok(cp);
  }
}
