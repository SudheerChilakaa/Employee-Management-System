package com.sudheer.emp_management.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.sudheer.emp_management.dtos.AttendanceResponseDto;
import com.sudheer.emp_management.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
	
	@Autowired
	private AttendanceService attendanceService;
	
	@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	@PostMapping("/checkin")
	public ResponseEntity<AttendanceResponseDto> checkIn(@RequestParam Long emp_id) {
		return ResponseEntity.ok(attendanceService.checkIn(emp_id));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	@PostMapping("/checkout")
	public ResponseEntity<AttendanceResponseDto> checkOut(@RequestParam Long emp_id) {
	    return ResponseEntity.ok(attendanceService.checkOut(emp_id));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/employee/{emp_id}")
	public ResponseEntity<List<AttendanceResponseDto>> getAttendanceByEmployee(@PathVariable Long empId) {
	    return ResponseEntity.ok(attendanceService.getAttendanceByEmployee(empId));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/date")
	public ResponseEntity<List<AttendanceResponseDto>> getAttendanceByDate(@RequestParam String date) {
	    LocalDate localDate = LocalDate.parse(date);
	    return ResponseEntity.ok(attendanceService.getAttendanceByDate(localDate));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/all")
	public ResponseEntity<List<AttendanceResponseDto>> getAllAttendance() {
	    return ResponseEntity.ok(attendanceService.getAllAttendance());
	}

}
