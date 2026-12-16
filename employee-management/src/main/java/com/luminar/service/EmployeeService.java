package com.luminar.service;
import com.luminar.entity.*;
public interface EmployeeService { void saveEmployee(Employee e); java.util.List<Employee> getAllEmployees(); Employee getEmployeeById(Integer id); void deleteEmployee(Integer id); Employee login(String email,String password); Employee findByEmail(String email); java.util.List<Employee> search(String keyword); }