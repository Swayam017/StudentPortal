package com.becoder.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class CourseProgress {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  private String courseName;
  private int progress; // 0-100
  private boolean completed;

  @ManyToOne
  @JoinColumn(name="student_id")
  private Student student;
}