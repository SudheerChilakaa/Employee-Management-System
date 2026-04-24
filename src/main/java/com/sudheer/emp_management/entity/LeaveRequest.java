package com.sudheer.emp_management.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
