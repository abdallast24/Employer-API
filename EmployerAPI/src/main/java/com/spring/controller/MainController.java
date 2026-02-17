package com.spring.controller;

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

import com.spring.model.Employer;
import com.spring.service.EmployerService;

@RestController
@RequestMapping("/api")
public class MainController {

	@Autowired
	private EmployerService employerService;

	@GetMapping("/employers")
	public List<Employer> getAllEmployers() {
		return employerService.getEmployers();
	}

	@GetMapping("/employers/{id}")
	public Employer getEmployer(@PathVariable("id") int id) {
		return employerService.getEmployerByID(id);

	}

	@PostMapping("/employers")
	public Employer addEmployer(@RequestBody Employer employer) {
		return employerService.addEmployer(employer);
	}

	@PutMapping("/employers")
	public Employer updateEmployer(@RequestBody Employer employer) {

		if (employerService.getEmployerByID(employer.getId()) == null)
			throw new RuntimeException("Can't find employer with id = " + employer.getId());

		return employerService.addEmployer(employer);

	}

	@DeleteMapping("/employers/{id}")
	public void deleteEmployer(@PathVariable("id") int id) {

		if (employerService.getEmployerByID(id) == null)
			throw new RuntimeException("Can't find employer with id = " + id);

		employerService.deleteEmployerByID(id);

	}
	
	@GetMapping("/employers/search/{name}")
	public List<Employer>getEmployersBySearch(@PathVariable String name){
		return employerService.getEmployersBySearch(name);
	}

}
