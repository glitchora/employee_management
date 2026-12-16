package com.luminar.service;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.luminar.entity.*;
import com.luminar.repository.*;
@Service
public class EmployeeServiceImpl implements EmployeeService {
 @Autowired private EmployeeRepository repository;
 public void saveEmployee(Employee e){repository.saveAndFlush(e);} public List<Employee> getAllEmployees(){return repository.findAll();} public Employee getEmployeeById(Integer id){return repository.findById(id).orElse(null);} public void deleteEmployee(Integer id){repository.deleteById(id);} public Employee login(String email,String password){return repository.findByEmailAndPassword(email,password);} public Employee findByEmail(String email){return repository.findByEmailIgnoreCase(email).orElse(null);} public List<Employee> search(String keyword){return repository.findByNameContainingIgnoreCase(keyword);}
}
