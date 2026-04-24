package com.sudheer.emp_management.service;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sudheer.emp_management.dtos.ActivityLogDto;
import com.sudheer.emp_management.entity.ActivityLog;
import com.sudheer.emp_management.entity.ActivityLog.Action;
import com.sudheer.emp_management.entity.Employee;
import com.sudheer.emp_management.entity.User.Role;
import com.sudheer.emp_management.repository.ActivityLogRepository;
import com.sudheer.emp_management.repository.EmployeeRepository;

@Service
public class ActivityLogServiceImpl implements ActivityLogService {
	@Autowired
	private ActivityLogRepository activityLogRepository;
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	 public void logAction(ActivityLog.Action action, Employee employee, Role role) {		 
	        ActivityLog activityLog = new ActivityLog(action);
	        activityLog.setEmployee(employee);
	        activityLog.setDoneBy(role.name());
	        activityLogRepository.save(activityLog);
	    }
	
	@Override
	public ActivityLog createLog(ActivityLogDto log,Long empId, Role role) {
		
	    Employee employee = employeeRepository.findById(empId)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));
		Action logAction = log.getAction();
		ActivityLog activityLog = new ActivityLog(logAction);
	    activityLog.setEmployee(employee);
	    activityLog.setDoneBy(role.name());
		return activityLogRepository.save(activityLog);
	}

	@Override
	public List<ActivityLog> getLogsByEmployeeId(Long employeeId) {
		Employee emp = employeeRepository.findById(employeeId).
				orElseThrow(() -> new RuntimeException("employee not found with id : {}" + employeeId));
		return activityLogRepository.findByEmployee(emp);
	}

	@Override
	public List<ActivityLog> getAllLogs() {
		return activityLogRepository.findAll();
	}

}
