package com.demo.springjdbc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.springjdbc.entity.StudentAttendance;
import com.demo.springjdbc.repository.AttendanceRepository;

@Service
public class AttendanceServiceImpl implements AttendanceService {
	@Autowired
	private AttendanceRepository attendanceRepository;

	@Override
	public List<StudentAttendance> getAttendanceByStudentId(Long studentId) {
		return attendanceRepository.findByStudentId(studentId);
	}

	@Override
	public StudentAttendance saveAttendance(StudentAttendance attendance) {
		return attendanceRepository.save(attendance);
	}

	@Override
	public String deleteAttendance(Long id) {
		attendanceRepository.deleteById(id);
		return "deleted";
	}

	@Override
	public long countByStudentId(Long studentId) {
		return attendanceRepository.countByStudentId(studentId);
	}

	@Override
	public long countByStudentIdAndStatus(Long studentId, String status) {
		return attendanceRepository.countByStudentIdAndStatus(studentId, status);
	}

	@Override
	public double getAttendancePercentage(Long studentId) {
		double presentDays = attendanceRepository.countByStudentIdAndStatus(studentId, "Present");
		double absentDays = attendanceRepository.countByStudentIdAndStatus(studentId, "Absent");
		double totalDays = presentDays + absentDays;
		return (totalDays == 0.0) ? 0.0 : ((presentDays / (totalDays)) * 100);
	}
}
