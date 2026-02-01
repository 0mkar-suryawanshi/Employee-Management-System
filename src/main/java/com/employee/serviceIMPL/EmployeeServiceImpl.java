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
	public Optional<Employee> findEmpById(Integer id) {
		Optional<Employee> findEmployee = employeeRepo.findById(id);

		if (findEmployee.isPresent()) {
			return findEmployee;
		} else {
			return null;

		}
	}

	@Override
	public String updateEmployee(Integer id, Employee employee) {
		
		Optional<Employee> findEmployeeOptional = employeeRepo.findById(id);
		if(findEmployeeOptional.isPresent())
		{
			employeeRepo.save(employee);
            return "Updated Successfully";
		}
		else {
			return "Employee Not Found";
		}
	
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> findAllEmployees = employeeRepo.findAll();
		return findAllEmployees;
	}

}
