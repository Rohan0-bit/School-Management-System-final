package com.demo.springjdbc.service;

import java.util.List;

import com.demo.springjdbc.entity.StudentAttendance;

public interface AttendanceService {
	public List<StudentAttendance> getAttendanceByStudentId(Long studentId);

	public StudentAttendance saveAttendance(StudentAttendance attendance);

	public String deleteAttendance(Long id);

	long countByStudentId(Long studentId);

	long countByStudentIdAndStatus(Long studentId, String status);

	public double getAttendancePercentage(Long studentId);
}
