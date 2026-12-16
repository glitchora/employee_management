package com.luminar.service;
import com.luminar.entity.*;
public interface DepartmentService { void saveDepartment(Department d); java.util.List<Department> getAllDepartments(); Department getDepartmentById(Integer id); void deleteDepartment(Integer id); }