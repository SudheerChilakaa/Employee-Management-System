package com.sudheer.emp_management.service;

import java.util.List;

import com.sudheer.emp_management.dtos.EmployeeDocumentDto;
import com.sudheer.emp_management.entity.EmployeeDocument;

public interface EmployeeDocumentService {

	  EmployeeDocument uploadDocument(EmployeeDocumentDto document, Long empId);
	    List<EmployeeDocument> getDocumentsByEmployeeId(Long employeeId);
	    void deleteDocument(Long id);
	
}
