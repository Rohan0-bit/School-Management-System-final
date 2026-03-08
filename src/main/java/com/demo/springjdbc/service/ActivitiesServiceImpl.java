package com.demo.springjdbc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.demo.springjdbc.entity.StudentActivities;
import com.demo.springjdbc.repository.ActivitiesRepository;

@Service
public class ActivitiesServiceImpl implements ActivitiesService {
	@Autowired
	private ActivitiesRepository repository;

	@Override
	public List<StudentActivities> getActivitiesByStudentId(Long studentId) {
		return repository.findByStudentId(studentId);
	}

	@Override
	public StudentActivities saveActivity(StudentActivities activity) {
		return repository.save(activity);
	}

	@Override
	public String deleteActivity(Long studentId) {
		try {
			repository.deleteById(studentId);
			return "successful";
		} catch (EmptyResultDataAccessException e) {
			return "activity not found";
		}
	}
}
