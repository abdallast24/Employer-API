package com.spring.service;

import java.util.List;

import com.spring.model.Employer;

public interface EmployerService {

	public List<Employer> getEmployers();

	public Employer getEmployerByID(int id);

	public Employer addEmployer(Employer employer);

	public void deleteEmployerByID(int id);

	public List<Employer> getEmployersBySearch(String name);

}
