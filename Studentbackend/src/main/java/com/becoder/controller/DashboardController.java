package com.becoder.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.becoder.repository.*;
import com.becoder.model.*;
import java.time.*;
import java.util.*;
import java.util.stream.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

  @Autowired private StudentRepository studentRepo;
  @Autowired private StudySessionRepository sessionRepo;
  @Autowired private CourseProgressRepository courseRepo;
  @Autowired private AttendanceRepository attendanceRepo;
  @Autowired private ClassScheduleRepository scheduleRepo;

  @GetMapping("/{studentId}")
  public ResponseEntity<?> getDashboard(@PathVariable Long studentId) {
    var student = studentRepo.findById(studentId).orElseThrow();
    // upcoming classes next 7 days
    var upcoming = scheduleRepo.findByStudentIdAndClassTimeAfter(studentId, LocalDateTime.now()).stream()
            .filter(c -> c.getClassTime().isBefore(LocalDateTime.now().plusDays(7)))
            .sorted(Comparator.comparing(ClassSchedule::getClassTime))
            .collect(Collectors.toList());

    // study hours this week
    LocalDate today = LocalDate.now();
    LocalDate weekStart = today.with(DayOfWeek.MONDAY);
    LocalDateTime ws = weekStart.atStartOfDay();
    LocalDateTime we = LocalDateTime.now();
    var sessions = sessionRepo.findByStudentIdAndStartTimeBetween(studentId, ws, we);
    long totalMinutesWeek = sessions.stream().mapToLong(StudySession::getDurationMinutes).sum();
    double totalHoursWeek = totalMinutesWeek / 60.0;

    // weekly series last 7 days
    List<Double> last7 = new ArrayList<>();
    for(int i=6;i>=0;i--){
      LocalDate d = today.minusDays(i);
      LocalDateTime sdt = d.atStartOfDay();
      LocalDateTime edt = d.plusDays(1).atStartOfDay();
      var ss = sessionRepo.findByStudentIdAndStartTimeBetween(studentId, sdt, edt);
      long m = ss.stream().mapToLong(StudySession::getDurationMinutes).sum();
      last7.add(m/60.0);
    }

    // course progress
    var courses = courseRepo.findByStudentId(studentId);
    long completedCount = courses.stream().filter(CourseProgress::isCompleted).count();
    long ongoingCount = courses.size() - completedCount;

    // attendance percent
    var attendance = attendanceRepo.findByStudentId(studentId);
    long totalDays = attendance.size();
    long presentDays = attendance.stream().filter(Attendance::isPresent).count();
    double attendancePercent = totalDays==0?0: (presentDays*100.0/totalDays);

    // longest streak (consecutive present days)
    Set<LocalDate> presentSet = attendance.stream().filter(Attendance::isPresent).map(Attendance::getDate).collect(Collectors.toSet());
    int longestStreak = 0;
    for(LocalDate d : presentSet){
      if(!presentSet.contains(d.minusDays(1))){
        int len = 0; LocalDate cur = d;
        while(presentSet.contains(cur)){ len++; cur = cur.plusDays(1); }
        longestStreak = Math.max(longestStreak, len);
      }
    }

    Map<String,Object> resp = new HashMap<>();
    resp.put("studentName", student.getName());
    resp.put("upcomingClasses", upcoming);
    resp.put("weeklyStudyHours", totalHoursWeek);
    resp.put("weeklySeries", last7);
    resp.put("progress", courses);
    resp.put("completedCourses", completedCount);
    resp.put("ongoingCourses", ongoingCount);
    resp.put("attendancePercent", attendancePercent);
    resp.put("longestStreak", longestStreak);
    return ResponseEntity.ok(resp);
  }
}
