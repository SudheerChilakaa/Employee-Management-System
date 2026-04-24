package com.sudheer.emp_management.dtos;

import java.time.LocalDate;
import lombok.Data;

@Data
public class LeaveRequestCreateDto {

	private Long employeeId;

	private LocalDate fromDate;

	private LocalDate toDate;

	private String reason;

}
