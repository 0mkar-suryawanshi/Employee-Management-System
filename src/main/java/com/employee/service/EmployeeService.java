package com.employee.service;

import java.util.List;
import java.util.Optional;

import com.employee.model.Employee;

public interface EmployeeService {

	public Employee addEmployee(Employee employee);

	public String removeEmployee(Integer id);

	public Optional<Employee> findEmpById(Integer id);

	public String updateEmployee(Integer id, Employee emlEmployee);

	public List<Employee> getAllEmployee();
}
