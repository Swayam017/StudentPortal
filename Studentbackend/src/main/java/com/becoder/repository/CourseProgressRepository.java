package com.becoder.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.becoder.model.CourseProgress;

public interface CourseProgressRepository extends JpaRepository<CourseProgress,Long> {
	  List<CourseProgress> findByStudentId(Long studentId);
	}
