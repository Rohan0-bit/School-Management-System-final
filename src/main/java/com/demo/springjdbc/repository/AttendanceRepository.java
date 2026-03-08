package com.demo.springjdbc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.springjdbc.entity.StudentAttendance;

@Repository
public interface AttendanceRepository extends JpaRepository<StudentAttendance, Long> {
	List<StudentAttendance> findByStudentId(Long studentId);

	long countByStudentId(Long studentId);

	long countByStudentIdAndStatus(Long studentId, String status);
}
