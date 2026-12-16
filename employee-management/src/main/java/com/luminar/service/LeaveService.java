package com.luminar.service;
import com.luminar.entity.*;
public interface LeaveService { void saveLeave(LeaveRequest l); java.util.List<LeaveRequest> getAllLeaves(); java.util.List<LeaveRequest> getEmployeeLeaves(Employee e); LeaveRequest getLeaveById(Integer id); long countPending(); void deleteByEmployee(Employee employee); }