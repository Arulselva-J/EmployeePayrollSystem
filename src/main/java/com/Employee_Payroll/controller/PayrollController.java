package com.Employee_Payroll.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee_Payroll.model.Payroll;
import com.Employee_Payroll.service.PayrollService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payroll")
@RequiredArgsConstructor
public class PayrollController {
	
	 private final PayrollService payrollService;
	 
	 @PostMapping("/generate/{empId}/{month}")
	 public Payroll generatePayroll(@PathVariable Long empId,@PathVariable String month) {
		 
		 return payrollService.generatePayroll(empId, month);
	 }

}
