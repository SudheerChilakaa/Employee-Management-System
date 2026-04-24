package com.sudheer.emp_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.sudheer.emp_management.dtos.LeaveRequestCreateDto;
import com.sudheer.emp_management.entity.Employee;
import com.sudheer.emp_management.entity.LeaveRequest;
import com.sudheer.emp_management.entity.LeaveRequest.LeaveStatus;
import com.sudheer.emp_management.repository.EmployeeRepository;
import com.sudheer.emp_management.repository.LeaveRequestRepository;

@Service
public class LeaveRequestServiceImpl implements LeaveRequestService {

	@Autowired
	private LeaveRequestRepository repository;
	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	@Override
	public LeaveRequest applyLeave(LeaveRequestCreateDto dto) {
		// Get logged-in user from Spring Security
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		// Extract username of logged-in user
		String username = authentication.getName();
		// Fetch full User entity from database
		List<Employee> employees = employeeRepository.findByName(username);
		if(employees.isEmpty()) {
			throw new RuntimeException("Employee not Found");
		}
		Employee employee = employees.get(0);		

		// Validate dates
		if (dto.getFromDate().isAfter(dto.getToDate())) {
			throw new RuntimeException("FromDate cannot be after ToDate");
		}
		// Create LeaveRequest entity
		LeaveRequest leave = LeaveRequest.builder().employeeId(employee.getEmpId()) // logged-in employee id
				.fromDate(dto.getFromDate()).toDate(dto.getToDate()).reason(dto.getReason()).status(LeaveStatus.PENDING) // default
																															// status
				.build();
		// Save and return
		return repository.save(leave);
	}

	@Override
	public LeaveRequest approveLeave(Long id) {
		LeaveRequest leave = repository.findById(id).orElseThrow(() -> new RuntimeException("Leave not found"));
		leave.setStatus(LeaveStatus.APPROVED);
		return repository.save(leave);
	}

	@Override
	public LeaveRequest rejectLeave(Long id) {
		LeaveRequest leave = repository.findById(id).orElseThrow(() -> new RuntimeException("Leave not Found"));
		leave.setStatus(LeaveStatus.REJECTED);
		return repository.save(leave);
	}

	@Override
	public List<LeaveRequest> getEmployeeLeaves(Long employeeId) {
		 Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		    //  Check if logged-in user is ADMIN
		    boolean isAdmin = auth.getAuthorities().stream()
		            .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
		    //  If ADMIN - allow directly
		    if (isAdmin) {
		        return repository.findByEmployeeId(employeeId);
		    }
		    //  Otherwise must be EMPLOYEE - check ownership
		    String username = auth.getName();
		    List<Employee> employees = employeeRepository.findByName(username);
		    if(employees.isEmpty()) {
		    	throw new RuntimeException("Employee not found");
		    }
		    Employee employee = employees.get(0);	
		    if (employee.getEmpId() != employeeId) {
		        throw new RuntimeException("Access Denied");
		    }
		    return repository.findByEmployeeId(employeeId);
	}
	
	@Override
	public List<LeaveRequest> getAllLeaves() {
		return repository.findAll();
	}

}



