package com.sudheer.emp_management.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sudheer.emp_management.dtos.DepartmentDto;
import com.sudheer.emp_management.entity.Department;
import com.sudheer.emp_management.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	@Autowired
	private DepartmentRepository departmentRepository;

	@Override
	public Department createDepartment(DepartmentDto department) {
		Department newDepartment = new Department(
				department.getDepartmentName(),
				department.getDescription()
				);
		return departmentRepository.save(newDepartment);

	}

	@Override
	public Department getDepartmentById(Long id) {
		return departmentRepository.findById(id).
				orElseThrow(() -> new RuntimeException("Department not found with id : {} " + id));
	}
	
	@Override
	public Department updateDepartment(Long id, DepartmentDto department) {
		Department existingDept = departmentRepository.findById(id).
				orElseThrow(() -> new RuntimeException("Department not found"));
		existingDept.setDepartmentName(department.getDepartmentName());
		existingDept.setDescription(department.getDescription());
		return departmentRepository.save(existingDept);
	}

	@Override
	public List<Department> getAllDepartments() {
		return departmentRepository.findAll();
	}

	@Override
	public void deleteDepartment(Long id) {
		departmentRepository.findById(id).
				orElseThrow(() -> new RuntimeException("Department not found with id : " + id));
		departmentRepository.deleteById(id);
	}

}
