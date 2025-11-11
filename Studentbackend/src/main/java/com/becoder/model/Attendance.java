package com.becoder.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Attendance {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  private LocalDate date;
  private boolean present;

  @ManyToOne
  @JoinColumn(name="student_id")
  private Student student;
  // getters/setters
}
