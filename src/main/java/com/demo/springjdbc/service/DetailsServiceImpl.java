package com.demo.springjdbc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.springjdbc.entity.StudentDetails;
import com.demo.springjdbc.repository.DetailsRepository;

@Service
public class DetailsServiceImpl implements DetailsService {
	@Autowired
	private DetailsRepository repository;

	@Override
	public StudentDetails getDetailsByStudentId(Long studentId) {
		return repository.findByStudentId(studentId);
	}

	@Override
	public StudentDetails saveDetails(StudentDetails details) {
		return repository.save(details);
	}

	@Override
	public String deleteDetails(Long id) {
		StudentDetails details = repository.findByStudentId(id);
		repository.deleteById(details.getId());
		return "successful";
	}
}
