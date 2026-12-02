package com.sudheer.emp_management.entity;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@DynamicUpdate
@NoArgsConstructor
@Table(name = "department")
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "departmentId")
	private Long departmentId;

	@Column(name="department_name" , nullable = false)
	private String departmentName;

	@Column(name="description",nullable = false)
	private String description;

	@Column(name = "created_at")
	@CreationTimestamp
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	@UpdateTimestamp
	private LocalDateTime updatedAt;

	@OneToMany(mappedBy = "department")				 // Because the relationship is mapped by the Employee.department field,
	@JsonIgnore										 // the Employee table contains the foreign key (department_id), not the Department table.
	private List<Employee> employees; 				// One Department can have many Employees

	public Department(String department_name, String description) {
		super();
		this.departmentName = department_name;
		this.description = description;
	}

}
