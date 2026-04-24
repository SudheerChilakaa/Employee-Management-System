package com.sudheer.emp_management.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sudheer.emp_management.entity.Employee;
import com.sudheer.emp_management.entity.EmployeeDocument;

@Repository
public interface EmployeeDocumentRepository extends JpaRepository<EmployeeDocument, Long> {
	List<EmployeeDocument> findByEmployee(Employee employee);
	List<EmployeeDocument> findByEmployeeEmpId(Long empId); 
}
