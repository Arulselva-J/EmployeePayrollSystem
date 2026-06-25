package com.Employee_Payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Employee_Payroll.model.Employee;
import com.Employee_Payroll.model.Payroll;

@Repository
public interface PayrollRepository extends JpaRepository< Payroll,Long> {
	
	 boolean existsByEmployeeAndMonth(Employee employee, String month);

}
