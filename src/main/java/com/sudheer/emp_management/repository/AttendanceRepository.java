package com.sudheer.emp_management.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sudheer.emp_management.entity.Attendance;
import com.sudheer.emp_management.entity.Employee;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

	Optional<Attendance> findByEmployeeAndDate(Employee employee, LocalDate today);
	List<Attendance> findByEmployee(Employee employee);
	List<Attendance> findByDate(LocalDate date);
	Optional<Attendance> findTopByEmployeeOrderByCheckInDesc(Employee employee);
	
	// add convenience methods
//    List<Attendance> findByEmployeeId(Long empId);
//    Optional<Attendance> findTopByEmployeeIdOrderByCheckInDesc(Long empId);
	
}
