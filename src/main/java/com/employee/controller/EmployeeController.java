package com.employee.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.model.Employee;
import com.employee.serviceIMPL.EmployeeServiceImpl;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private EmployeeServiceImpl employeeServiceImpl;

	@PostMapping(path = "/add")
	public Employee addEmployee(@RequestBody Employee employee) {

		return employeeServiceImpl.addEmployee(employee);
	}

	@DeleteMapping(path = "/remove/{id}")
	public String removeEmployee(@PathVariable Integer id) {
		return employeeServiceImpl.removeEmployee(id);
	}

	@GetMapping(path = "get/{id}")
	public Optional<Employee> findEmpById(@PathVariable Integer id) {
		return employeeServiceImpl.findEmpById(id);
	}

	@PutMapping(path = "update/{id}")
	public String updateEmployee(@PathVariable Integer id, @RequestBody Employee employee) {

		return employeeServiceImpl.updateEmployee(id, employee);
	}

	@GetMapping(path= "/getall")
	public List<Employee> getAllEmployee() {
		return employeeServiceImpl.getAllEmployee();
	}

}
