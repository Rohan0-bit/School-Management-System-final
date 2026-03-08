package com.demo.springjdbc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.springjdbc.entity.Student;
import com.demo.springjdbc.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	private StudentService services;

	@GetMapping
	public List<Student> getAllStudent() {
		return services.getAllStudents();
	}

	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable("id") Long id) {
		return services.getStudentById(id);
	}

	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable("id") Long id, @RequestBody Student student) {
		student.setId(id);
		return services.updateStudent(student);
	}

	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable("id") Long id) {
		services.deleteStudentById(id);
		return "student is successfully deleted with id: " + id;
	}

	@PostMapping
	public Student saveStudent(@RequestBody Student student) {
		return services.saveStudent(student);
	}
}
