package com.demo.springjdbc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.demo.springjdbc.entity.StudentPerformance;
import com.demo.springjdbc.service.PerformanceService;

@Controller
@RequestMapping("/performance")
public class PerformanceController {
	@Autowired
	private PerformanceService performanceService;

	@PostMapping("/add")
	public StudentPerformance addPerformance(@RequestBody StudentPerformance performance) {
		return performanceService.savePerformance(performance);
	}

	@GetMapping("/{id}")
	public List<StudentPerformance> getPerformance(@PathVariable Long id) {
		return performanceService.getPerformanceByStudentId(id);
	}
}
