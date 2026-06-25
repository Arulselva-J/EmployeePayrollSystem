package com.Employee_Payroll.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee_Payroll.model.Employee;
import com.Employee_Payroll.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
	
	@Autowired
	private final EmployeeRepository employeeRepository;
	
    @PostMapping
    public Employee register(@RequestBody Employee emp) {
        return employeeRepository.save(emp);
    }
    
    @GetMapping
    public List<Employee> getAll(){
		
    	return employeeRepository.findAll();
    }

}
