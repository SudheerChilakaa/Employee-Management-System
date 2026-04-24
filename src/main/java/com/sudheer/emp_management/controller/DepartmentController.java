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
import com.sudheer.emp_management.dtos.DepartmentDto;
import com.sudheer.emp_management.entity.Department;
import com.sudheer.emp_management.service.DepartmentService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;

	// Only ADMIN can add department
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<Department> createDepartment(@RequestBody DepartmentDto department) {
		log.info("Creating department with name : {}", department.getDepartmentName());
		return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.createDepartment(department));
	}

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@GetMapping
	public ResponseEntity<List<Department>> getAllDepartments() {
		log.info("Fetching all departments");
		return ResponseEntity.ok(departmentService.getAllDepartments());
	}

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@GetMapping("/{id}")
	public ResponseEntity<Department> getDepartment(@PathVariable Long id) {
		log.info("Fetching department with id : {}",id);
		return ResponseEntity.ok(departmentService.getDepartmentById(id));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<Department> updateDepartment(@PathVariable Long id, @RequestBody DepartmentDto department) {
		log.info("Updating department with id : {}", id);
		return ResponseEntity.ok(departmentService.updateDepartment(id, department));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteDepartment(@PathVariable Long id) {
		log.info("Deleting department id : {}", id);
			departmentService.deleteDepartment(id);
		return ResponseEntity.ok("Department deleted successfully");
	}

}
