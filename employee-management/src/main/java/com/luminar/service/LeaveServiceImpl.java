package com.luminar.service;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.luminar.entity.*;
import com.luminar.repository.*;
@Service
public class LeaveServiceImpl implements LeaveService {
 @Autowired private LeaveRequestRepository repository;
 public void saveLeave(LeaveRequest l){repository.save(l);} public List<LeaveRequest> getAllLeaves(){return repository.findAllByOrderByLeaveIdDesc();} public List<LeaveRequest> getEmployeeLeaves(Employee e){return repository.findByEmployeeOrderByLeaveIdDesc(e);} public LeaveRequest getLeaveById(Integer id){return repository.findById(id).orElse(null);} public long countPending(){return repository.countByStatus("Pending");} public void deleteByEmployee(Employee e){repository.deleteByEmployee(e);}
}
