package com.sudheer.emp_management.dtos;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sudheer.emp_management.entity.ActivityLog.Action;

import lombok.Data;

@Data
public class ActivityLogDto {

	    @JsonProperty("activity_action")
	    private Action action;

	    @JsonProperty("employee_id")
	    private Integer employeeId;

	    @JsonProperty("done_by")
	    private Long doneBy;

	    @JsonProperty("timestamp")
	    private LocalDateTime timestamp;

	
}
	 