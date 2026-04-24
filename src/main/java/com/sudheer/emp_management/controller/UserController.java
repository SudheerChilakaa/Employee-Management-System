package com.sudheer.emp_management.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sudheer.emp_management.dtos.LoginRequestDto;
import com.sudheer.emp_management.dtos.LoginResponseDto;
import com.sudheer.emp_management.dtos.UserDto;
import com.sudheer.emp_management.entity.User;
import com.sudheer.emp_management.service.UserService;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;
	 
	@PostMapping("/registration")
	public ResponseEntity<User> createUser(@RequestBody UserDto user) {
		log.info("Creating user with username : {} ", user.getUsername());
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> loginAdmin(@RequestBody LoginRequestDto loginrequest) {
		LoginResponseDto response  = userService.loginAdmin(loginrequest);
		log.info("Login attempt for username: {}", loginrequest.getUsername());
		 return ResponseEntity.ok(response);
	}
	
	@GetMapping
	public ResponseEntity<List<User>> getAllUsers() {
		return ResponseEntity.ok(userService.getAllUsers());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<User>  getUser(@PathVariable Long id) {
		return ResponseEntity.ok(userService.getUserById(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody UserDto user) {
		return ResponseEntity.ok(userService.updateUser(id, user)); 
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id) {
		log.info("Deleting user with id; {}", id);
		userService.deleteUser(id);
		log.info("User deleted Succesfully with Id: {}", id);
		return ResponseEntity.ok("User deleted successfully");
	}   
}
