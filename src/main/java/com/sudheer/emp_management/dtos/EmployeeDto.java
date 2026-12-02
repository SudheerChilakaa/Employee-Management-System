package com.sudheer.emp_management.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import com.sudheer.emp_management.entity.Employee.Gender;
import com.sudheer.emp_management.entity.Employee.Status;

@Data
public class EmployeeDto {

	@JsonProperty("empName")
	private String name;

	@JsonProperty("empMail")
	private String email;

	@JsonProperty("empContact")
	private String contact;

	@JsonProperty("empGender")
	private Gender gender;

	@JsonProperty("empDesignation")
	private String designation;

	@JsonProperty("empSalary")
	private Double salary;

	@JsonProperty("empStatus")
	private Status status;

	@JsonProperty("departmentId")
	private Long departmentId;
	
}
