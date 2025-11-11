package com.becoder.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Student {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;

  private String email;
  private String phone;
  private String address;

  @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
  private List<CourseProgress> courses;

  @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
  private List<Attendance> attendanceList;

  @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
  private List<StudySession> sessions;

  @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
  private List<ClassSchedule> upcomingClasses;

}
