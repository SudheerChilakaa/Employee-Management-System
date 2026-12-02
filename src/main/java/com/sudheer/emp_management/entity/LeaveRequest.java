package com.sudheer.emp_management.entity;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor     
@AllArgsConstructor    
@Builder               
public class LeaveRequest {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private Long employeeId; // from employee table
	private LocalDate fromDate;
	private LocalDate toDate;
	private String reason;
	@Enumerated(EnumType.STRING)
	private LeaveStatus status;
	
	public enum LeaveStatus {
	    PENDING,
	    APPROVED,
	    REJECTED
	}	
}
