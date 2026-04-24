package com.sudheer.emp_management.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.sudheer.emp_management.dtos.EmployeeDto;
import com.sudheer.emp_management.dtos.ResetEmployeePasswordRequestDto;
import com.sudheer.emp_management.dtos.ResetEmployeePasswordResponseDto;
import com.sudheer.emp_management.entity.ActivityLog;
import com.sudheer.emp_management.entity.Department;
import com.sudheer.emp_management.entity.Employee;
import com.sudheer.emp_management.entity.User;
import com.sudheer.emp_management.entity.Employee.Gender;
import com.sudheer.emp_management.entity.Employee.Status;
import com.sudheer.emp_management.repository.DepartmentRepository;
import com.sudheer.emp_management.repository.EmployeeRepository;
import com.sudheer.emp_management.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private DepartmentRepository departmentRepository;
	@Autowired
	private ActivityLogService activityLogService;
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	@Transactional
	public Employee createEmployee(EmployeeDto employee) {
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		User adminUser = userRepository.findByUsername(username).
				orElseThrow(() -> new RuntimeException("User not Found"));
		Department department = departmentRepository.findById(employee.getDepartmentId()).
				orElseThrow(() -> new RuntimeException("Department not found"));
		Employee employeedata = new Employee(
				        		employee.getName(),
				        		employee.getEmail(),
				        		employee.getContact(),
				        		employee.getGender(),
				        		employee.getDesignation(),
				        		employee.getSalary(),
				        		employee.getStatus(),
				        		department
								);
		employeedata.setCreatedBy(adminUser.getRole().name());
		Employee savedEmployee = employeeRepository.save(employeedata); 
		User employeeUser = new User();
		employeeUser.setUsername(savedEmployee.getName());
		employeeUser.setPassword(passwordEncoder.encode("default123"));
		employeeUser.setRole(User.Role.EMPLOYEE);
		employeeUser.setStatus(User.Status.ACTIVE);
		userRepository.save(employeeUser);
		
		activityLogService.logAction(ActivityLog.Action.ADD_EMPLOYEE, savedEmployee, adminUser.getRole());
		return employeeRepository.findById(savedEmployee.getEmpId()).orElseThrow(() -> new RuntimeException("Employee not found"));
	}

	@Override
	public Employee getEmployeeById(Long id) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String loggedInUsername = authentication.getName();
		 Employee employee = employeeRepository.findById(id)
		            .orElseThrow(() -> new RuntimeException("Employee not found"));
		 boolean isAdmin = authentication.getAuthorities().stream()
		            .anyMatch(role -> role.getAuthority().equals("ROLE_ADMIN"));
		 if (!isAdmin && !employee.getName().equals(loggedInUsername)) {
		        throw new RuntimeException("Access Denied! You can view only your own profile.");
		    }
		 return employee;
	}

	@Override
	@Transactional
	public Employee updateEmployee(Long id, EmployeeDto employee) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		User adminUser = userRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("User not found"));
		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
		existingEmployee.setName(employee.getName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setContact(employee.getContact());
		existingEmployee.setGender(employee.getGender());
		existingEmployee.setDesignation(employee.getDesignation());
		existingEmployee.setSalary(employee.getSalary());
		existingEmployee.setStatus(employee.getStatus());
		Department department = departmentRepository.findById(employee.getDepartmentId())
				.orElseThrow(() -> new RuntimeException("Department not found"));
		existingEmployee.setDepartment(department);
		Employee updatedEmployee = employeeRepository.save(existingEmployee);
		activityLogService.logAction(ActivityLog.Action.UPDATE_EMPLOYEE, updatedEmployee, adminUser.getRole()); // Long user ID 
		return employeeRepository.findById(updatedEmployee.getEmpId()).orElseThrow(() -> new RuntimeException("Employee not found after update"));
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	public void deleteEmployee(Long id) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		User adminUser = userRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("User not found"));
		Employee deleteEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));
		activityLogService.logAction(ActivityLog.Action.DELETE_EMPLOYEE, deleteEmployee, adminUser.getRole()); // Long user ID 
		employeeRepository.delete(deleteEmployee);
	}
	
	@Override
	public ResetEmployeePasswordResponseDto resetEmployeePassword(ResetEmployeePasswordRequestDto resetPassword) {
		if (!resetPassword.getSetPassword().equals(resetPassword.getConfirmPassword())) {
			throw new RuntimeException("Passwords do not match");
		}
		Employee employee = employeeRepository.findByEmail(resetPassword.getEmail())
				.orElseThrow(() -> new RuntimeException("Employee not found with email: " + resetPassword.getEmail()));
		String username = employee.getName();
		if (username == null) {
			throw new RuntimeException("Username not found for employee");
		}
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("User account not found for username: " + username));
		user.setPassword(passwordEncoder.encode(resetPassword.getSetPassword()));
		userRepository.save(user);
		return new ResetEmployeePasswordResponseDto(username , "Password Successfuly Changed ");
	}

}
