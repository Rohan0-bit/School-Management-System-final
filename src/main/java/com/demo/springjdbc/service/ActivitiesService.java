package com.demo.springjdbc.service;

import java.util.List;

import com.demo.springjdbc.entity.StudentActivities;

public interface ActivitiesService {
	public List<StudentActivities> getActivitiesByStudentId(Long studentId);

	public StudentActivities saveActivity(StudentActivities activity);

	public String deleteActivity(Long id);
}
