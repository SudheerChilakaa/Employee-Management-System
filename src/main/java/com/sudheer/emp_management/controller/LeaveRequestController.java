package com.sudheer.emp_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sudheer.emp_management.dtos.LeaveRequestCreateDto;
import com.sudheer.emp_management.entity.LeaveRequest;
import com.sudheer.emp_management.service.LeaveRequestService;
import com.sudheer.emp_management.service.LeaveRequestServiceImpl;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveRequestController {

	@Autowired
	private LeaveRequestServiceImpl service;

	@PostMapping("/apply")
	@PreAuthorize("hasRole('EMPLOYEE')")
	public ResponseEntity<LeaveRequest> applyLeave(@RequestBody LeaveRequestCreateDto dto) {
		LeaveRequest leave = service.applyLeave(dto);
		return ResponseEntity.ok(leave);
	}

	@PutMapping("/approve/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<LeaveRequest> approveLeave(@PathVariable Long id) {
		LeaveRequest leave = service.approveLeave(id);
		return ResponseEntity.ok(leave);
	}

	@PutMapping("/reject/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<LeaveRequest> rejectLeave(@PathVariable Long id) {
		LeaveRequest leave = service.rejectLeave(id);
		return ResponseEntity.ok(leave);
	}

	@GetMapping("/employee/{employeeId}")
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	public ResponseEntity<List<LeaveRequest>> getEmployeeLeaves(@PathVariable Long employeeId) {
	    List<LeaveRequest> leaves = service.getEmployeeLeaves(employeeId);
	    return ResponseEntity.ok(leaves);
	}
	
	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<LeaveRequest>> getAllLeaves() {
		List<LeaveRequest> leaves = service.getAllLeaves();
		return ResponseEntity.ok(leaves);
	}
}
