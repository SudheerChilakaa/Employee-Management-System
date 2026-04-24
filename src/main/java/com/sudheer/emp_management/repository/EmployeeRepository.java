package com.sudheer.emp_management.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sudheer.emp_management.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	// derived query methods
	Optional<Employee> findByEmail(String email);
	List<Employee> findByName(String name);
}
