package com.demo.springjdbc.service;

import com.demo.springjdbc.entity.StudentDetails;

public interface DetailsService {
	public StudentDetails getDetailsByStudentId(Long studentId);

	public StudentDetails saveDetails(StudentDetails details);

	public String deleteDetails(Long id);
}
