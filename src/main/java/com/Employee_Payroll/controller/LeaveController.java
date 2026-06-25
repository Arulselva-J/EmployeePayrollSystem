package com.Employee_Payroll.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee_Payroll.model.Employee;
import com.Employee_Payroll.model.LeaveRequest;
import com.Employee_Payroll.repository.EmployeeRepository;
import com.Employee_Payroll.repository.LeaveRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveController {
	
	@Autowired
	private final LeaveRepository leaveRepository;
	
	private final EmployeeRepository employeeRepository;
	
	@PostMapping("/{empId}")
	public LeaveRequest applyLeave(@PathVariable Long empId,@RequestBody LeaveRequest request) {
		
		Employee emp=employeeRepository.findById(empId).orElseThrow();
		
		request.setEmployee(emp);
		return leaveRepository.save(request);
	}
	
	@PostMapping("/approve/{id}")
	public LeaveRequest approveLeave(@PathVariable Long id) {
		
		 LeaveRequest leave=leaveRepository.findById(id).orElseThrow();
		 
		 leave.setApproved(true);
		 return leaveRepository.save(leave);
		
	}
	
	

}
