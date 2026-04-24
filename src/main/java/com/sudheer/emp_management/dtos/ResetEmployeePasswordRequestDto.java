package com.sudheer.emp_management.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ResetEmployeePasswordRequestDto {

	@JsonProperty("email")
	private String email;
	
	@JsonProperty("set_password")
	private String setPassword;
	
	@JsonProperty("confirm_password")
	private String confirmPassword;
	
}
