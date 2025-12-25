package com.apicrud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apicrud.dao.EmployeeDao;
import com.apicrud.entity.Employee;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeDao dao;
	
	
	public Employee addempl(Employee emp) {
		return dao.addemp(emp);
	}
	
	public List<Employee> getall(){
		return dao.getall();
	}
	
	public Employee getbyid(int id) {
		return dao.getbyid(id);
	}
	
	public Employee updateemp(Employee emp) {
		return dao.updateemp(emp);
	}
	
	public String deleteemp(int id) {
		return dao.deleteemp(id);
	}
}
