package com.sudheer.emp_management.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "employees")
public class Employee {

	@PrePersist
	protected void onCreate() {
		if (this.joinDate == null) {
			this.joinDate = LocalDate.now();
		}
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "emp_id")
	private Long empId;

	@Column(name = "emp_name")
	private String name;

	@Column(name = "emp_mail", nullable = false, unique = true)
	private String email;

	@Column(name = "emp_contact", nullable = false, length = 10)
	private String contact;

	@Column(name = "emp_gender")
	@Enumerated(EnumType.STRING)
	private Gender gender;

	@Column(name = "emp_designation", nullable = false)
	private String designation;

	@Column(name = "emp_salary", nullable = false)
	private Double salary;

	@Column(name = "join_date")
	private LocalDate joinDate;

	@Enumerated(EnumType.STRING)
	private Status status;

	@Column(name = "created_at")
	@CreationTimestamp
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	@UpdateTimestamp
	private LocalDateTime updatedAt;
	
	@Column(name = "created_by")
	private String createdBy;

	@ManyToOne
	@JoinColumn(name = "department_id") // The foreign key column is department_id in the Employee table.
	private Department department;

	@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<ActivityLog> logs;

	@OneToMany(mappedBy = "employee")
	private List<EmployeeDocument> documents;
	
	@JsonIgnore
	@OneToMany(mappedBy = "employee")
	private List<Attendance> attendance;

	public enum Gender {
		Male, Female, Other
	}

	public enum Status {
		ACTIVE, RESIGNED
	}

	public Employee(String name, String email, String contact, Gender gender, String designation, Double salary,
			Status status, Department department) {
		super();
		this.name = name;
		this.email = email;
		this.contact = contact;
		this.gender = gender;
		this.designation = designation;
		this.salary = salary;
		this.status = status;
		this.department = department;
	}

}
