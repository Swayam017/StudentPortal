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
public class StudySession {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  private LocalDateTime startTime;
  private LocalDateTime endTime;
  private long durationMinutes;

  @ManyToOne
  @JoinColumn(name="student_id")
  private Student student;
  // getters/setters
}
