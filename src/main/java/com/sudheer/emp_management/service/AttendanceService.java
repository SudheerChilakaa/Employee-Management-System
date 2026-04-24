package com.sudheer.emp_management.service;

import java.time.LocalDate;
import java.util.List;
import com.sudheer.emp_management.dtos.AttendanceResponseDto;

public interface AttendanceService {

	AttendanceResponseDto checkIn(Long empId);
	AttendanceResponseDto checkOut(Long empId);
	List<AttendanceResponseDto> getAttendanceByEmployee(Long empId);
	List<AttendanceResponseDto> getAttendanceByDate(LocalDate date);
	List<AttendanceResponseDto> getAllAttendance();

}
	