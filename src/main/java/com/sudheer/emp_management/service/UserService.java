package com.sudheer.emp_management.service;

import java.util.List;
import java.util.Optional;

import com.sudheer.emp_management.dtos.LoginRequestDto;
import com.sudheer.emp_management.dtos.LoginResponseDto;
import com.sudheer.emp_management.dtos.UserDto;
import com.sudheer.emp_management.entity.User;

public interface UserService {

	User createUser(UserDto user);
	User getUserById(Long id);
	User updateUser(Long id, UserDto user);
	List<User> getAllUsers();
	void deleteUser(Long id);
	User findByUsername(String username);		
	LoginResponseDto loginAdmin(LoginRequestDto loginAdmin);

}
