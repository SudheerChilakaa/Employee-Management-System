package com.sudheer.emp_management.service;

import java.util.List;

import com.sudheer.emp_management.dtos.DepartmentDto;
import com.sudheer.emp_management.entity.Department;

public interface DepartmentService {
	Department createDepartment(DepartmentDto department);
	Department getDepartmentById(Long id);
	Department updateDepartment(Long id, DepartmentDto department);
	List<Department> getAllDepartments();
	void deleteDepartment(Long id);

}
