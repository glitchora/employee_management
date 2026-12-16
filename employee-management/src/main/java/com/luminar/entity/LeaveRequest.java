package com.luminar.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import org.springframework.format.annotation.DateTimeFormat;
@Entity
@Table(name="leave_requests")
public class LeaveRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 @Column(name="leave_id")
 private Integer leaveId;
 @ManyToOne @JoinColumn(name="employee")
 private Employee employee;
 @Column(name="leave_type")
 private String leaveType;
 @Column(name="from_date")
 @DateTimeFormat(pattern="yyyy-MM-dd")
 private LocalDate fromDate;
 @Column(name="to_date")
 @DateTimeFormat(pattern="yyyy-MM-dd")
 private LocalDate toDate;
 @Column(name="reason", columnDefinition="TEXT")
 private String reason;
 @Column(name="status")
 private String status;
 @Column(name="applied_date")
 private LocalDate appliedDate;
 public LeaveRequest() {}
 public long getDays(){ return fromDate==null || toDate==null ? 0 : ChronoUnit.DAYS.between(fromDate,toDate)+1; }
 public Integer getLeaveId(){ return leaveId; }
 public void setLeaveId(Integer leaveId){ this.leaveId=leaveId; }
 public Employee getEmployee(){ return employee; }
 public void setEmployee(Employee employee){ this.employee=employee; }
 public String getLeaveType(){ return leaveType; }
 public void setLeaveType(String leaveType){ this.leaveType=leaveType; }
 public LocalDate getFromDate(){ return fromDate; }
 public void setFromDate(LocalDate fromDate){ this.fromDate=fromDate; }
 public LocalDate getToDate(){ return toDate; }
 public void setToDate(LocalDate toDate){ this.toDate=toDate; }
 public String getReason(){ return reason; }
 public void setReason(String reason){ this.reason=reason; }
 public String getStatus(){ return status; }
 public void setStatus(String status){ this.status=status; }
 public LocalDate getAppliedDate(){ return appliedDate; }
 public void setAppliedDate(LocalDate appliedDate){ this.appliedDate=appliedDate; }
}
