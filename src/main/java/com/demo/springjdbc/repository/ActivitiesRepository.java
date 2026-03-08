package com.demo.springjdbc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.springjdbc.entity.StudentActivities;

@Repository
public interface ActivitiesRepository extends JpaRepository<StudentActivities, Long> {
	public List<StudentActivities> findByStudentId(Long studentId);
}
