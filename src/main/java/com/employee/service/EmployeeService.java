package com.employee.service;

import java.util.List;

import com.employee.model.Employee;

public interface EmployeeService {
				public Employee addEmployee(Employee employee);
				public String removeEmployee(Integer id);
				public Employee findEmpById(Integer id);
				public String updateEmployee(Employee employee);
				public List<Employee> getAllEmployee();
}
