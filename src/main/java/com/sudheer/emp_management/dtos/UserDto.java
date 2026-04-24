package com.sudheer.emp_management.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sudheer.emp_management.entity.User.Role;
import com.sudheer.emp_management.entity.User.Status;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
public class UserDto {
	@JsonProperty("username")
	private String username;
	
	@JsonProperty("password")
	private String password;
	
	@JsonProperty("role")
	private Role role;
	
	@JsonProperty("status")
	private Status status;
	
	
	
	
}
