package com.Employee_Payroll.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Employee_Payroll.model.Employee;
import com.Employee_Payroll.model.LeaveRequest;
import com.Employee_Payroll.model.Payroll;
import com.Employee_Payroll.repository.EmployeeRepository;
import com.Employee_Payroll.repository.LeaveRepository;
import com.Employee_Payroll.repository.PayrollRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PayrollService {
	
	private final EmployeeRepository employeeRepository;
	private final LeaveRepository leaveRepository;
	private final PayrollRepository payrollRepository; 
	
	public Payroll generatePayroll(Long empId, String month) {
		
		Employee emp=employeeRepository.findById(empId).orElseThrow(()->new RuntimeException("Employee not found"));
		
		if(payrollRepository.existsByEmployeeAndMonth(emp, month)) {
			
			throw new RuntimeException("Payroll already generated for this mont");
		}
		
		List<LeaveRequest> leaves=leaveRepository.findByEmployeeAndApprovedIsTrue(emp);
		
		  long leaveDays = leaves.stream()
		            .filter(l -> l.getStartDate().getMonthValue() == Integer.parseInt(month.split("-")[1]))
		            .mapToInt(LeaveRequest::getDaysRequested)
		            .sum();
		  
		  double perDaySalary=emp.getBasicSalary()/30;
		  double leaveDeduction=Math.max(0,(leaveDays-emp.getLeaveBalance())*perDaySalary);
		  double grossSalary=emp.getBasicSalary()+emp.getHra()-emp.getDeductions();
		  double netSalary=grossSalary-leaveDeduction;
		  
		  int newBalance =(emp.getLeaveBalance()-(int) leaveDays);
		  emp.setLeaveBalance(Math.max(0, newBalance));
		  employeeRepository.save(emp);
		  
		  Payroll payroll=new Payroll();
		  
		  payroll.setEmployee(emp);
		  payroll.setMonth(month);
		  payroll.setGrossSalary(grossSalary);
		  payroll.setLeaveDeduction(leaveDeduction);
		  payroll.setNetSalary(netSalary);
		  
		  
      return payrollRepository.save(payroll);		  
		
	}

}
