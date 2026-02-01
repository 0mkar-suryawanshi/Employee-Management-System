package com.employee.serviceIMPL;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.model.Employee;
import com.employee.repository.EmployeeRepo;
import com.employee.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepo employeeRepo;
	@Override
	public Employee addEmployee(Employee employee) {
		return employeeRepo.save(employee);
	}

	@Override
	public String removeEmployee(Integer id) {
		employeeRepo.deleteById(id);
		return "Delete Data Successfully";
	}

	@Override
	public Employee findEmpById(Integer id) {
		Optional<Employee> findEmployeeOptional = employeeRepo.findById(id);
		return  findEmployeeOptional;
	}

	@Override
	public String updateEmployee(Employee employee) {
		return null;
	}

	@Override
	public List<Employee> getAllEmployee() {
		return null;
	}

}
