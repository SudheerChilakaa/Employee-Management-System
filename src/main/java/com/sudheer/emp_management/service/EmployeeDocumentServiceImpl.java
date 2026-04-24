package com.sudheer.emp_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.sudheer.emp_management.dtos.EmployeeDocumentDto;
import com.sudheer.emp_management.entity.Employee;
import com.sudheer.emp_management.entity.EmployeeDocument;
import com.sudheer.emp_management.entity.User;
import com.sudheer.emp_management.repository.EmployeeDocumentRepository;
import com.sudheer.emp_management.repository.EmployeeRepository;
import com.sudheer.emp_management.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmployeeDocumentServiceImpl implements EmployeeDocumentService {
	@Autowired
	private EmployeeDocumentRepository employeeDocumentRepository;
	@Autowired
	private EmployeeRepository employeeRepository;
	@Autowired
	private UserRepository userRepository;

	@Override
	public EmployeeDocument uploadDocument(EmployeeDocumentDto document, Long empId) {
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();
		User loggedInUser  = userRepository.findByUsername(username).
				orElseThrow(() -> new RuntimeException("User not Found"));
	    Employee employee = employeeRepository.findById(empId)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));
	    String roleName = loggedInUser.getRole().name();
	    log.info("Logged in User role : {}"+roleName);
	    if(loggedInUser.getRole() == User.Role.EMPLOYEE) {
	        if(!employee.getName().equalsIgnoreCase(username)) {
	            throw new RuntimeException("You can upload documents only for your own profile");
	        }
	    }
	    
	    EmployeeDocument employeeDocument = new EmployeeDocument(
	    		document.getDocumentName(),
	    		document.getDocumentType(),
	    		document.getFilePath()
	    		);
	    employeeDocument.setEmployee(employee);
	    return employeeDocumentRepository.save(employeeDocument);
	}

	@Override
	public List<EmployeeDocument> getDocumentsByEmployeeId(Long employeeId) {
		Employee emp = employeeRepository.findById(employeeId).orElseThrow(() -> new RuntimeException("User not found with id : {}" + employeeId));
		return employeeDocumentRepository.findByEmployee(emp);
	}

	@Override
	public void deleteDocument(Long id) {
		employeeDocumentRepository.findById(id).orElseThrow(() -> new RuntimeException("Document not found with id : {}" + id));
		employeeDocumentRepository.deleteById(id);
	}

}
