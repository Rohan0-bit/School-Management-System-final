package com.demo.springjdbc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.springjdbc.entity.StudentActivities;
import com.demo.springjdbc.service.ActivitiesService;

@RestController
@RequestMapping("/activities/{id}")
public class ActivitiesController {
	@Autowired
	private ActivitiesService services;

	@GetMapping
	public List<StudentActivities> getActivitiesByStudentId(@PathVariable Long studentId) {
		return services.getActivitiesByStudentId(studentId);
	}

	@PostMapping
	public StudentActivities saveActivity(@RequestBody StudentActivities activity) {
		return services.saveActivity(activity);
	}

	@DeleteMapping
	public String deleteActivity(@PathVariable Long id) {
		return services.deleteActivity(id);
	}
}
