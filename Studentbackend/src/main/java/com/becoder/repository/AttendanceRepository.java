package com.becoder.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.becoder.model.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance,Long> {
	  List<Attendance> findByStudentId(Long studentId);
	  Optional<Attendance> findByStudentIdAndDate(Long studentId, LocalDate date);
	}
