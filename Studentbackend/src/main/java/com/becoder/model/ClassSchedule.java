package com.becoder.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ClassSchedule {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  private String subject;
  private LocalDateTime classTime;
  private String joinLink; // optional
  @ManyToOne
  @JoinColumn(name="student_id")
  private Student student;
  // getters/setters
}
