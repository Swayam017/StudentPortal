package com.becoder.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.becoder.model.StudySession;

public interface StudySessionRepository extends JpaRepository<StudySession,Long> {
	  List<StudySession> findByStudentIdAndStartTimeBetween(Long studentId, LocalDateTime start, LocalDateTime end);
	}