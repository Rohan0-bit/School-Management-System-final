package com.demo.springjdbc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.springjdbc.entity.StudentPerformance;
import com.demo.springjdbc.repository.PerformanceRepository;

@Service
public class PerformanceServiceImpl implements PerformanceService {
	@Autowired
	private PerformanceRepository repository;

	public List<StudentPerformance> getPerformanceByStudentId(Long studentId) {
		return repository.findByStudentId(studentId);
	}

	@Override
	public StudentPerformance savePerformance(StudentPerformance performance) {
		return repository.save(performance);
	}
}
