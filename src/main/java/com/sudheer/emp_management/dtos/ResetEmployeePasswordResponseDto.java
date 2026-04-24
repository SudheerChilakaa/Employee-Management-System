package com.sudheer.emp_management.dtos;

import lombok.Data;

@Data
public class ResetEmployeePasswordResponseDto {

	private String username;
    private String password;
    private String message;

	
	public ResetEmployeePasswordResponseDto(String username, String message) {
		super();
		this.username = username;
		this.message = message;
	}	
	
}
