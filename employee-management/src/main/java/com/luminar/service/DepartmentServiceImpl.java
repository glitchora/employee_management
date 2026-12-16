package com.luminar.service;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.luminar.entity.*;
import com.luminar.repository.*;
@Service
public class DepartmentServiceImpl implements DepartmentService {
 @Autowired private DepartmentRepository repository;
 public void saveDepartment(Department d){repository.save(d);} public List<Department> getAllDepartments(){return repository.findAll();} public Department getDepartmentById(Integer id){return repository.findById(id).orElse(null);} public void deleteDepartment(Integer id){repository.deleteById(id);}
}
