package com.sudheer.emp_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sudheer.emp_management.dtos.EmployeeDto;
import com.sudheer.emp_management.dtos.ResetEmployeePasswordRequestDto;
import com.sudheer.emp_management.dtos.ResetEmployeePasswordResponseDto;
import com.sudheer.emp_management.entity.Employee;
import com.sudheer.emp_management.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@PostMapping("/reset-password")
	public ResponseEntity<ResetEmployeePasswordResponseDto> resetPassword(
			@RequestBody ResetEmployeePasswordRequestDto resetPassword) {
		log.info("Reset password request for email: {}", resetPassword.getEmail());
		ResetEmployeePasswordResponseDto response = employeeService.resetEmployeePassword(resetPassword);
		return ResponseEntity.ok(response);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<Employee> createEmployee(@RequestBody EmployeeDto employee) {
		 log.info("Creating employee with name: {}", employee.getName());
		return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmployee(employee));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployees() {
		log.info("Fetching all employees");
		return ResponseEntity.ok(employeeService.getAllEmployees());
	}

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) { 
		 log.info("Fetching employee with id: {}", id);
		return ResponseEntity.ok(employeeService.getEmployeeById(id));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody EmployeeDto employee) {
		 log.info("Updating employee with id: {}", id);
		return ResponseEntity.ok(employeeService.updateEmployee(id, employee));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
		 log.info("Deleting employee with id: {}", id);
		employeeService.deleteEmployee(id);
		return ResponseEntity.ok("Employee deleted successfully");
	}

}
