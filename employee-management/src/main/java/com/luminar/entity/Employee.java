package com.luminar.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
@Entity
@Table(name="employees")
public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 @Column(name="employee_id")
 private Integer employeeId;
 @Column(name="name", nullable=false)
 private String name;
 @Column(name="email", nullable=false, unique=true)
 private String email;
 @Column(name="password", nullable=false)
 private String password;
 @Column(name="phone")
 private String phone;
 @Column(name="gender")
 private String gender;
 @Column(name="designation")
 private String designation;
 @Column(name="salary")
 private Double salary;
 @Column(name="joining_date")
 @DateTimeFormat(pattern="yyyy-MM-dd")
 private LocalDate joiningDate;
 @Column(name="address")
 private String address;
 @ManyToOne @JoinColumn(name="department")
 private Department department;
 public Employee() {}
 public Integer getEmployeeId(){ return employeeId; }
 public void setEmployeeId(Integer employeeId){ this.employeeId=employeeId; }
 public String getName(){ return name; }
 public void setName(String name){ this.name=name; }
 public String getEmail(){ return email; }
 public void setEmail(String email){ this.email=email; }
 public String getPassword(){ return password; }
 public void setPassword(String password){ this.password=password; }
 public String getPhone(){ return phone; }
 public void setPhone(String phone){ this.phone=phone; }
 public String getGender(){ return gender; }
 public void setGender(String gender){ this.gender=gender; }
 public String getDesignation(){ return designation; }
 public void setDesignation(String designation){ this.designation=designation; }
 public Double getSalary(){ return salary; }
 public void setSalary(Double salary){ this.salary=salary; }
 public LocalDate getJoiningDate(){ return joiningDate; }
 public void setJoiningDate(LocalDate joiningDate){ this.joiningDate=joiningDate; }
 public String getAddress(){ return address; }
 public void setAddress(String address){ this.address=address; }
 public Department getDepartment(){ return department; }
 public void setDepartment(Department department){ this.department=department; }
}
