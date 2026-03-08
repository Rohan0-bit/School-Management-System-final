package com.demo.springjdbc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.springjdbc.entity.StudentAttendance;
import com.demo.springjdbc.service.AttendanceService;

@RestController
@RequestMapping("/student/{id}/attendance")
public class StudentAttendanceController {
	@Autowired
	private AttendanceService service;

	@GetMapping
	public List<StudentAttendance> getAttendanceByStudentId(@PathVariable Long id) {
		return service.getAttendanceByStudentId(id);
	}

	@GetMapping("/percentage")
	public double getStudentAttendancePercentage(@PathVariable Long id) {
		return service.getAttendancePercentage(id);
	}

}
