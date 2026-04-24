package com.sudheer.emp_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sudheer.emp_management.entity.ActivityLog;
import com.sudheer.emp_management.entity.Employee;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
	 List<ActivityLog> findByEmployee(Employee employee);
	 List<ActivityLog> findByEmployeeEmpId(Long empId);
}
