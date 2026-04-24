package com.sudheer.emp_management.entity;

import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "activity_logs")
public class ActivityLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="log_id")
	private Long logId;

	@Column(name="action")
	@Enumerated(EnumType.STRING)
	private Action action;

	public enum Action {
		ADD_EMPLOYEE, UPDATE_EMPLOYEE, DELETE_EMPLOYEE
	}
	
	@ManyToOne
	@JoinColumn(name = "employee_id")
	@JsonIgnore
	private Employee employee;

	@Column(name = "done_by")
	private String doneBy;
	
	@Column(name="timestamp")
	@CreationTimestamp
	private LocalDateTime timestamp;

	public ActivityLog(Action action) {
		this.action = action;
	}
	
	
	
}
