package com.sudheer.emp_management.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import com.sudheer.emp_management.entity.Employee.Gender;
import com.sudheer.emp_management.entity.Employee.Status;

@Data
public class EmployeeDto {

	@JsonProperty("emp_name")
	private String name;

	@JsonProperty("emp_mail")
	private String email;

	@JsonProperty("emp_contact")
	private String contact;

	@JsonProperty("emp_gender")
	private Gender gender;

	@JsonProperty("emp_designation")
	private String designation;

	@JsonProperty("emp_salary")
	private Double salary;

	@JsonProperty("emp_status")
	private Status status;

	@JsonProperty("department_id")
	private Long departmentId;

}
