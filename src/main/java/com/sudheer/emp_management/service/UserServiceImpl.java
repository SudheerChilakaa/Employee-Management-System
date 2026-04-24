package com.sudheer.emp_management.service;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sudheer.emp_management.config.JwtUtil;
import com.sudheer.emp_management.dtos.LoginRequestDto;
import com.sudheer.emp_management.dtos.LoginResponseDto;
import com.sudheer.emp_management.dtos.UserDto;
import com.sudheer.emp_management.entity.User;
import com.sudheer.emp_management.entity.User.Role;
import com.sudheer.emp_management.entity.User.Status;
import com.sudheer.emp_management.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private JwtUtil jwtUtil;

	@Value("${app.admin.limit}")
	private int adminLimit;

	@Override
	public User createUser(UserDto user) {
		if (user.getRole() == Role.ADMIN) {
			long adminCount = userRepository.countByRole(Role.ADMIN);
			if (adminCount >= adminLimit) {
				throw new IllegalStateException("Admin limit reached. Maximum allowed admins: " + adminLimit);
			}
		}

		User userEntity = new User(
				user.getUsername(),
				passwordEncoder.encode(user.getPassword()),
				user.getRole(),
				user.getStatus()
				);
		return userRepository.save(userEntity); 
		
	}

	@Override
	public LoginResponseDto loginAdmin(LoginRequestDto loginAdmin) {

		// 1️ Fetch user
		User user = userRepository.findByUsername(loginAdmin.getUsername())
				.orElseThrow(() -> new RuntimeException("User not found"));
		// 2️ Check Role 
		if (user.getRole() != Role.ADMIN && user.getRole() != Role.EMPLOYEE) {
			throw new RuntimeException("Access denied. Invalid role.");
		}
		// 3️ Match password
		if (!passwordEncoder.matches(loginAdmin.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid credentials");
		}
		// 4️ Generate JWT and Return
		String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
		return new LoginResponseDto(
				user.getUsername(),
				user.getRole().name(),
				token
				);

	}

	@Override
	public User getUserById(Long id) {
		return userRepository.findById(id).orElse(null);
	}

	@Override
	public User updateUser(Long id, UserDto user) {
		User existingUser = userRepository.
				findById(id).orElseThrow(() -> new RuntimeException("User not found"));
		
		if(user.getRole() == Role.ADMIN) {
			long adminCount = userRepository.countByRole(Role.ADMIN);
			if(adminCount >= adminLimit) {
				throw new IllegalStateException("Admin limit reached. Maximum allowed admins:" + adminLimit);
			}
		}
		
		existingUser.setUsername(user.getUsername());
		if(user.getPassword() != null && !user.getPassword().isEmpty()){
			existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
		}
		existingUser.setRole(user.getRole());
		existingUser.setStatus(user.getStatus());
		return userRepository.save(existingUser);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public void deleteUser(Long id) {
		userRepository.findById(id).
				orElseThrow(() -> new RuntimeException("User not found with id: "+ id));
		userRepository.deleteById(id);
	}

	@Override
	public User findByUsername(String username) {
		return userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found with username : " + username));
	}

}
