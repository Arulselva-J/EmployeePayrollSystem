package com.Employee_Payroll.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class LeaveRequest {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY )
	private Long id;
	
	@ManyToOne
	private Employee employee;
	
	private int daysRequested;
	
	private LocalDate startDate;
	
	private String reason;
	
	private boolean approved=false;


	

}
