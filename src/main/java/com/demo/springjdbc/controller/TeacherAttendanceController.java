package com.demo.springjdbc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.demo.springjdbc.entity.StudentAttendance;
import com.demo.springjdbc.service.AttendanceService;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_attendance")
public class TeacherAttendanceController {
	@Autowired
	private AttendanceService service;

	@GetMapping
	public List<StudentAttendance> getAttendanceByStudentId(@PathVariable Long id) {
		return service.getAttendanceByStudentId(id);
	}

	@PostMapping("/add")
	public StudentAttendance addAttendance(@PathVariable Long id, @RequestBody StudentAttendance attendance) {
		return service.saveAttendance(attendance);
	}

	@DeleteMapping("/delete/{attendanceId}")
	public String deleteAttendance(@PathVariable Long id) {
		return service.deleteAttendance(id);
	}

	@GetMapping("/percentage")
	public double getStudentAttendancePercentage(@PathVariable Long id) {
		return service.getAttendancePercentage(id);
	}
}
