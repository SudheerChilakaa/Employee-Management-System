package com.sudheer.emp_management.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class DepartmentDto {

	@JsonProperty("department_name")
	private String departmentName;

	@JsonProperty("description")
	private String description;

}
