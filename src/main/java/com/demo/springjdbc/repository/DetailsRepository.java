package com.demo.springjdbc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.springjdbc.entity.StudentDetails;

public interface DetailsRepository extends JpaRepository<StudentDetails, Long> {
	StudentDetails findByStudentId(Long studentId);
}
