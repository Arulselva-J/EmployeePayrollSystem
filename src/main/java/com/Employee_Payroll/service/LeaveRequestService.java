package com.Employee_Payroll.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee_Payroll.model.Employee;
import com.Employee_Payroll.model.LeaveRequest;
import com.Employee_Payroll.repository.EmployeeRepository;
import com.Employee_Payroll.repository.LeaveRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LeaveRequestService {
	
	@Autowired
	private final LeaveRepository leaveRepository;
	
	@Autowired
	private final EmployeeRepository employeeRepository;
	
	public LeaveRequest applyLeave(Long empId,LeaveRequest request) {
		
		Employee employee=employeeRepository.findById(empId).orElseThrow();
		
		if(request.getDaysRequested()<=0){
			
			 throw new IllegalArgumentException("Leave days must be greater than 0");
		}
		
		 request.setEmployee(employee);
	        request.setApproved(false); 
	        
	        return leaveRepository.save(request);
		
	}
	
	public List<LeaveRequest> getAllLeaves(){
		return leaveRepository.findAll();
		
		
	}
	
	public LeaveRequest approveLeave(Long leaveId) {
		
		LeaveRequest leave=leaveRepository.findById(leaveId).orElseThrow();
		
		if(leave.isApproved()) {
			
			 throw new IllegalStateException("Leave already approved");
			
		}
		
		 leave.setApproved(true);
	        return leaveRepository.save(leave);
	}
	
	public LeaveRequest rejectLeave(Long leaveId) {
		
		LeaveRequest leave = leaveRepository.findById(leaveId).orElseThrow();
		
		leave.setApproved(false);
		return leaveRepository.save(leave);
		
	}
	
	public List<LeaveRequest> getLeavesByEmployee(Long empId){
		
		Employee emp = employeeRepository.findById(empId).orElseThrow();
		return leaveRepository.findByEmployeeAndApprovedIsTrue(emp);
	}

}
