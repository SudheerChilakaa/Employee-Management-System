package com.sudheer.emp_management.service;

import java.util.List;
import com.sudheer.emp_management.dtos.ActivityLogDto;
import com.sudheer.emp_management.entity.ActivityLog;
import com.sudheer.emp_management.entity.Employee;
import com.sudheer.emp_management.entity.User.Role;

public interface ActivityLogService {

	 ActivityLog createLog(ActivityLogDto log,Long empId, Role role);
	    List<ActivityLog> getLogsByEmployeeId(Long employeeId);
	    List<ActivityLog> getAllLogs();
	    void logAction(ActivityLog.Action action, Employee employee, Role role);
}
