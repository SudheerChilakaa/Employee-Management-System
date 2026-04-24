package com.sudheer.emp_management.entity;

import java.time.LocalDate;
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
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "attendance")
public class Attendance {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="employee_id")
	@JsonIgnore
	private Employee employee;
	
	@CreationTimestamp
	@Column(name="date")
	private LocalDate date;
	
	@Column(name="check_in")
	private LocalDateTime checkIn;
	
	@Column(name="check_out")
	private LocalDateTime checkOut;
	
	@Column(name="hours")
	private Double hours;
	
	@Column(name="status")
	@Enumerated(EnumType.STRING)
	private Status status;
	
	public enum Status{
		PRESENT,
		ABSENT,
		HALF_DAY
	}
	
}
