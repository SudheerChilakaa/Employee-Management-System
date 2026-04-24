package com.sudheer.emp_management.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;


@Data
public class EmployeeDocumentDto {

	
	@JsonProperty("document_name")
	private String documentName;
	
	@JsonProperty("document_type")
	private String documentType;
	
	@JsonProperty("filepath")
	private String filePath;

}
