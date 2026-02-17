package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.dao.EmployerDao;
import com.spring.model.Employer;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class EmployerServiceImpl implements EmployerService{
	
	@Autowired
	private EmployerDao dao;

	@Override
	public List<Employer> getEmployers() {
		return dao.findAll();
	}

	@Override
	public Employer getEmployerByID(int id) {
		return dao.findById(id).get();
	}

	@Override
	public Employer addEmployer(Employer employer) {
		return dao.save(employer);
	}

	@Override
	public void deleteEmployerByID(int id) {
		 dao.delete(getEmployerByID(id));
	}

	@Override
	public List<Employer> getEmployersBySearch(String name) {
		return dao.findByNameContaining(name);
	}
}
