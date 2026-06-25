package com.Employee_Payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Employee_Payroll.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

}
