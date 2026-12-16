package com.luminar.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.luminar.entity.LeaveRequest;
import com.luminar.entity.Employee;
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Integer> { java.util.List<LeaveRequest> findAllByOrderByLeaveIdDesc();
 java.util.List<LeaveRequest> findByEmployeeOrderByLeaveIdDesc(Employee employee);
 long countByStatus(String status);
 void deleteByEmployee(Employee employee); }