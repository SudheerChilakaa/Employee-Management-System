package com.sudheer.emp_management.service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sudheer.emp_management.dtos.AttendanceResponseDto;
import com.sudheer.emp_management.entity.Attendance;
import com.sudheer.emp_management.entity.Employee;
import com.sudheer.emp_management.repository.AttendanceRepository;
import com.sudheer.emp_management.repository.EmployeeRepository;


@Service
public class AttendanceServiceImpl implements AttendanceService {

	@Autowired
	private AttendanceRepository attendanceRepository;
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public AttendanceResponseDto checkIn(Long empId) {

	    Employee employee = employeeRepository.findById(empId).
	    		orElseThrow(() -> new RuntimeException("Employee not found"));
	    // get latest attendance record
	    Optional<Attendance> latestRecord = attendanceRepository.findTopByEmployeeOrderByCheckInDesc(employee);
	    // if last record exists and checkout not done → prevent new checkin
	    if (latestRecord.isPresent() && latestRecord.get().getCheckOut() == null) {
	        throw new RuntimeException(
	                "Already checked-in. Please checkout first."
	        );
	    }
	    Attendance attendance = new Attendance();
	    attendance.setEmployee(employee);
	    attendance.setDate(LocalDate.now());
	    attendance.setCheckIn(LocalDateTime.now());
	    attendance.setCheckOut(null);
	    attendance.setHours(null);
	    attendance.setStatus(null);

	    Attendance saved = attendanceRepository.save(attendance);

	    return mapToDto(saved);
	    
//	    return new AttendanceResponseDto(
//	            employee.getEmpId(),
//	            saved.getDate(),
//	            saved.getCheckIn(),
//	            saved.getCheckOut(),
//	            saved.getHours(),
//	            saved.getStatus().name()
//	    );
	}


	@Override
	public AttendanceResponseDto checkOut(Long empId) {

	    Employee employee = employeeRepository.findById(empId)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));

	    Attendance attendance = attendanceRepository.findTopByEmployeeOrderByCheckInDesc(employee)
	            .orElseThrow(() -> new RuntimeException("Please check-in first"));

	    if (attendance.getCheckOut() != null) {
	        throw new RuntimeException("Already checked-out");
	    }

	    LocalDateTime checkOutTime = LocalDateTime.now();
	    attendance.setCheckOut(checkOutTime);

//	    // calculate duration
//	    Duration duration =
//	            Duration.between(attendance.getCheckIn(), checkOutTime);
//
//	    double hours =
//	            duration.getSeconds() / 3600.0;
//
//	    hours =
//	            Math.round(hours * 100.0) / 100.0;

	    double hours = Math.round(
                Duration.between(attendance.getCheckIn(), checkOutTime)
                        .getSeconds() / 3600.0 * 100.0) / 100.0;
	    
	    attendance.setHours(hours);

	    // status logic
	    if (hours >= 8) {
	        attendance.setStatus(Attendance.Status.PRESENT);
	    }
	    else if (hours >= 4) {
	        attendance.setStatus(Attendance.Status.HALF_DAY);
	    }
	    else {
	        attendance.setStatus(Attendance.Status.ABSENT);
	    }

	    Attendance saved = attendanceRepository.save(attendance);

	    return mapToDto(saved);
	    
//	    return new AttendanceResponseDto(
//	            employee.getEmpId(),
//	            saved.getDate(),
//	            saved.getCheckIn(),
//	            saved.getCheckOut(),
//	            saved.getHours(),
//	            saved.getStatus().name()
//	    );
	}

    
    
	@Override
	public List<AttendanceResponseDto> getAttendanceByEmployee(Long empId) {

	    Employee employee = employeeRepository.findById(empId)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));

	    List<Attendance> list = attendanceRepository.findByEmployee(employee);

	    
//	    return list.stream().map(this::mapToDto).toList();
	    return list.stream()
	            .map(this::mapToDto)
	            .collect(Collectors.toList());	
	    
//	    return list.stream().map(att -> new AttendanceResponseDto(
//	                    employee.getEmpId(),
//	                    att.getDate(),
//	                    att.getCheckIn(),
//	                    att.getCheckOut(),
//	                    att.getHours(),
//	                    att.getStatus().name()
//	            ))
//	            .toList();
	}

	@Override
	public List<AttendanceResponseDto> getAttendanceByDate(LocalDate date) {

	    List<Attendance> list =  attendanceRepository.findByDate(date);

//	    return list.stream().map(this::mapToDto).toList();
	    return list.stream()
	            .map(this::mapToDto)
	            .collect(Collectors.toList());
	    
//	    return list.stream()
//	            .map(att -> new AttendanceResponseDto(
//	                    att.getEmployee().getEmpId(),
//	                    att.getDate(),
//	                    att.getCheckIn(),
//	                    att.getCheckOut(),
//	                    att.getHours(),
//	                    att.getStatus().name()
//	            ))
//	            .toList();
	}

	@Override
	public List<AttendanceResponseDto> getAllAttendance() {

	    List<Attendance> list = attendanceRepository.findAll();

//	    return list.stream().map(this::mapToDto).toList();

	    return list.stream()
	            .map(this::mapToDto)
	            .collect(Collectors.toList());
	    
//	    return list.stream()
//	            .map(att -> new AttendanceResponseDto(
//	                    att.getEmployee().getEmpId(),
//	                    att.getDate(),
//	                    att.getCheckIn(),
//	                    att.getCheckOut(),
//	                    att.getHours(),
//	                    att.getStatus().name()
//	            ))
//	            .toList();
	}

	//  ADD THIS METHOD at the bottom of the class
    private AttendanceResponseDto mapToDto(Attendance att) {
        return new AttendanceResponseDto(
                att.getEmployee().getEmpId(),
                att.getDate(),
                att.getCheckIn(),
                att.getCheckOut(),
                att.getHours(),
                att.getStatus() != null ? att.getStatus().name() : null
        );
    }
}

