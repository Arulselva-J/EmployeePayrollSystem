package com.Employee_Payroll.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Employee_Payroll.model.Employee;
import com.Employee_Payroll.model.LeaveRequest;

@Repository
public interface LeaveRepository extends JpaRepository<LeaveRequest,Long> {
	
	List<LeaveRequest> findByEmployeeAndApprovedIsTrue(Employee employee);

}
