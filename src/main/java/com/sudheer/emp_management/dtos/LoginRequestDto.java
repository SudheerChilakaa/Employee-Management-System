package com.sudheer.emp_management.dtos;

import lombok.Data;

@Data
public class LoginRequestDto {
	
	String username;
	String password;
	
	public LoginRequestDto() {
		
	}
	
	public LoginRequestDto(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
}
