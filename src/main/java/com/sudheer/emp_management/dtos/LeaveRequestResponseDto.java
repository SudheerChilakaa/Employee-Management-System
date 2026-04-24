package com.sudheer.emp_management.dtos;

import java.time.LocalDate;

import com.sudheer.emp_management.entity.LeaveRequest.LeaveStatus;

import lombok.Data;

@Data
public class LeaveRequestResponseDto {

	private Long id;

	private Long employeeId;

	private LocalDate fromDate;

	private LocalDate toDate;

	private String reason;

	private LeaveStatus status;

}
