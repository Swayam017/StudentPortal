package com.becoder.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.becoder.model.ClassSchedule;

public interface ClassScheduleRepository extends JpaRepository<ClassSchedule,Long> {
	  List<ClassSchedule> findByStudentIdAndClassTimeAfter(Long studentId, LocalDateTime after);
	}