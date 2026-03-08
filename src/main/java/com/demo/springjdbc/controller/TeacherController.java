package com.demo.springjdbc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.springjdbc.entity.Teacher;
import com.demo.springjdbc.repository.TeacherRepository;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
	@Autowired
	private TeacherRepository teacherRepo;

	@GetMapping("/{id}")
	public Teacher getTeacher(@PathVariable Long id) {
		return teacherRepo.findById(id).orElse(null);
	}

	@PostMapping("/add")
	public String addTeacher(@RequestBody Teacher teacher) {
		if (teacher != null) {
			teacherRepo.save(teacher);
		}
		return "successful";
	}
}
