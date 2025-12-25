package com.apicrud.controller;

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

import com.apicrud.entity.Employee;
import com.apicrud.service.EmployeeService;

@RestController
@RequestMapping("/company")
public class EmployeeController {

	@Autowired
	private EmployeeService service;
	
	
	@PostMapping("/addworker")
	public Employee addemp(@RequestBody Employee emp) {
		return service.addempl(emp);
	}
	
	@GetMapping("/getworker")
	public List<Employee> getall(){
		return service.getall();
	}
	
	@GetMapping("/getbyid/{id}")
	public Employee getbyid(@PathVariable int id) {
		return service.getbyid(id);
	}
	
	@PutMapping("/update")
	public Employee updateemp(@RequestBody Employee emp) {
		return service.updateemp(emp);
	}
	
	@DeleteMapping("/delete")
	public String deleteemp(int id) {
		return service.deleteemp(id);
	}
}
