package com.luminar.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.luminar.entity.Department;
public interface DepartmentRepository extends JpaRepository<Department, Integer> {  }