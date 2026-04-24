package com.sudheer.emp_management.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
	
	@PostMapping("/checkin")
	public ResponseEntity<AttendanceResponseDto> checkIn(@RequestParam Long emp_id) {
		return ResponseEntity.ok(attendanceService.checkIn(emp_id));
	}
	
	@PostMapping("/checkout")
	public ResponseEntity<AttendanceResponseDto> checkOut(@RequestParam Long emp_id) {
	    return ResponseEntity.ok(attendanceService.checkOut(emp_id));
	}
	
	@GetMapping("/employee/{emp_id}")
	public ResponseEntity<List<AttendanceResponseDto>>
	getAttendanceByEmployee(@PathVariable Long empId) {

	    return ResponseEntity.ok(
	            attendanceService.getAttendanceByEmployee(empId)
	    );
	}
	
	@GetMapping("/date")
	public ResponseEntity<List<AttendanceResponseDto>>
	getAttendanceByDate(@RequestParam String date) {

	    LocalDate localDate = LocalDate.parse(date);

	    return ResponseEntity.ok(
	            attendanceService.getAttendanceByDate(localDate)
	    );
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<AttendanceResponseDto>>
	getAllAttendance() {

	    return ResponseEntity.ok(
	            attendanceService.getAllAttendance()
	    );
	}

}
