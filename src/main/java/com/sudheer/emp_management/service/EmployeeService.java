package com.sudheer.emp_management.service;

import java.util.List;
import com.sudheer.emp_management.dtos.EmployeeDto;
import com.sudheer.emp_management.dtos.ResetEmployeePasswordRequestDto;
import com.sudheer.emp_management.dtos.ResetEmployeePasswordResponseDto;
import com.sudheer.emp_management.entity.Employee;

public interface EmployeeService {
	    Employee createEmployee(EmployeeDto employee);
	    Employee getEmployeeById(Long id);
	    Employee updateEmployee(Long id, EmployeeDto employee);
	    List<Employee> getAllEmployees();
	    void deleteEmployee(Long id);
	    ResetEmployeePasswordResponseDto resetEmployeePassword(ResetEmployeePasswordRequestDto resetPassword);
}
