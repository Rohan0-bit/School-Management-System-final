package com.demo.springjdbc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.springjdbc.entity.StudentPerformance;

public interface PerformanceRepository extends JpaRepository<StudentPerformance, Long> {
	List<StudentPerformance> findByStudentId(Long studentId);
}
