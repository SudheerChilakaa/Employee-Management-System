package com.sudheer.emp_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sudheer.emp_management.dtos.ActivityLogDto;
import com.sudheer.emp_management.entity.ActivityLog;
import com.sudheer.emp_management.entity.User.Role;
import com.sudheer.emp_management.service.ActivityLogService;

@RestController
@RequestMapping("/api/logs")
public class ActivityLogController {

	@Autowired
	private ActivityLogService activityLogService;
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ActivityLog createLog(@RequestBody ActivityLogDto log,@RequestParam Long empId,@RequestParam Role role){
//		return activityLogService.createLog(log);
		 return activityLogService.createLog(log, empId, role);
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@GetMapping("/employee/{employeeId}/")
	public List<ActivityLog> getLogsByEmployeeId(@PathVariable Long employeeId){
		return activityLogService.getLogsByEmployeeId(employeeId);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public List<ActivityLog> getAllLogs(){
		return activityLogService.getAllLogs();
	}
	
}
