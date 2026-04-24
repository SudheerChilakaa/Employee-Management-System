package com.sudheer.emp_management.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sudheer.emp_management.dtos.EmployeeDocumentDto;
import com.sudheer.emp_management.entity.EmployeeDocument;
import com.sudheer.emp_management.service.EmployeeDocumentService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/employee-documents")
public class EmployeeDocumentController {

	@Autowired
	private EmployeeDocumentService documentService;

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@PostMapping("/{empId}/upload")
	public ResponseEntity<EmployeeDocument> uploadDocument(@PathVariable Long empId, @RequestBody EmployeeDocumentDto document) {
		 log.info("Uploading document for employeeId: {}", empId);
		return ResponseEntity.status(HttpStatus.CREATED).body(documentService.uploadDocument(document, empId));
		}

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@GetMapping("/{employeeId}")
	public ResponseEntity<List<EmployeeDocument>> getDocumentsByEmployee(@PathVariable Long employeeId) {
		 log.info("Fetching documents for employeeId: {}", employeeId);
		return ResponseEntity.ok(documentService.getDocumentsByEmployeeId(employeeId));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteDocument(@PathVariable Long id) {
		 log.info("Deleting document with id: {}", id);
		documentService.deleteDocument(id);
		return ResponseEntity.ok("Document deleted successfully");
	}

}
