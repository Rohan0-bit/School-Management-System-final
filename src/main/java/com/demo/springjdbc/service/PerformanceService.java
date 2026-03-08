package com.demo.springjdbc.service;

import java.util.List;

import com.demo.springjdbc.entity.StudentPerformance;

public interface PerformanceService {
	List<StudentPerformance> getPerformanceByStudentId(Long studentId);

	StudentPerformance savePerformance(StudentPerformance performance);
}
