package com.Employee_Payroll.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Employee_Payroll.model.Employee;
import com.Employee_Payroll.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {
	
	private final EmployeeRepository employeeRepository;
	
	public Employee registerEmployee(Employee employee) {
		
		if(employee.getBasicSalary()<=0) {
			
			throw new IllegalArgumentException("Basic salary must be greater than 0");
		}
		return employeeRepository.save(employee);
	}
	public List<Employee> getAllEmployees(){
		
		return employeeRepository.findAll();
		
		}
	
	public Employee getEmployeeById(Long id) {
		
		return employeeRepository.findById(id)
	                .orElseThrow();
	}
	
	public Employee updateLeaveBalance(Long employeeId, int newBalance) {
		
		 Employee emp = getEmployeeById(employeeId);
		 emp.setLeaveBalance(newBalance);
		 return employeeRepository.save(emp);
		
	}
	
	  public void deleteEmployee(Long id) throws Exception {
	        if (!employeeRepository.existsById(id)) {
	            throw new Exception("Employee not found with ID: " + id);
	        }
	        employeeRepository.deleteById(id);
	    }
	
	

}
