package com.sudheer.emp_management.dtos;

import lombok.Data;

@Data
public class LoginResponseDto {

	String username;
	String role;
	String token;
	 
	public LoginResponseDto() {
		
	}
	
	public LoginResponseDto(String username, String role, String token) {
		super();
		this.username = username;
		this.role = role;
		this.token = token;
	}
	
	
	
}
