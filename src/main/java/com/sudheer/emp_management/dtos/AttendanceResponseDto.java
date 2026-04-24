package com.sudheer.emp_management.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AttendanceResponseDto {

    private Long employeeId;
    private LocalDate date;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private Double hours;
    private String status;

    public AttendanceResponseDto(Long employeeId,
                                 LocalDate date,
                                 LocalDateTime checkIn,
                                 LocalDateTime checkOut,
                                 Double hours,
                                 String status) {

        this.employeeId = employeeId;
        this.date = date;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.hours = hours;
        this.status = status;
    }

    // getters
}
