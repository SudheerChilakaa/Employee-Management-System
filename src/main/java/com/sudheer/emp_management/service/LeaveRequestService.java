package com.sudheer.emp_management.service;

import java.util.List;
import com.sudheer.emp_management.dtos.LeaveRequestCreateDto;
import com.sudheer.emp_management.entity.LeaveRequest;

public interface LeaveRequestService {

	LeaveRequest applyLeave(LeaveRequestCreateDto dto);

	LeaveRequest approveLeave(Long id);

	LeaveRequest rejectLeave(Long id);

	List<LeaveRequest> getEmployeeLeaves(Long employeeId);

	List<LeaveRequest> getAllLeaves();
}
