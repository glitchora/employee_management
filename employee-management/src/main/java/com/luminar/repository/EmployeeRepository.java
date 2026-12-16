package com.luminar.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.luminar.entity.Employee;
public interface EmployeeRepository extends JpaRepository<Employee, Integer> { Employee findByEmailAndPassword(String email, String password);
 java.util.List<Employee> findByNameContainingIgnoreCase(String keyword);
 boolean existsByEmailIgnoreCase(String email);
 java.util.Optional<Employee> findByEmailIgnoreCase(String email); }