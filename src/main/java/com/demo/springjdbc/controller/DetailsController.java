package com.demo.springjdbc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.springjdbc.entity.StudentDetails;
import com.demo.springjdbc.service.DetailsService;

@RestController
@RequestMapping("/students/{id}/details")
public class DetailsController {

	@Autowired
	private DetailsService service;

	@GetMapping()
	public StudentDetails getStudentDetailsById(@PathVariable("id") Long id) {
		return service.getDetailsByStudentId(id);
	}

	@PostMapping
	public StudentDetails saveDetails(@RequestBody StudentDetails details) {
		return service.saveDetails(details);
	}

	@DeleteMapping()
	public String deleteDetails(@PathVariable("id") Long id) {
		return service.deleteDetails(id);
	}
}
