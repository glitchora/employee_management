package com.luminar.controller;
import jakarta.servlet.http.HttpSession; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Controller; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.ModelAndView;
import com.luminar.entity.Admin; import com.luminar.service.*;
@Controller public class AdminController {
 @Autowired private AdminService adminService; @Autowired private EmployeeService employeeService; @Autowired private DepartmentService departmentService; @Autowired private LeaveService leaveService;
 @GetMapping("/admin") public ModelAndView loginPage(){return new ModelAndView("admin_login");}
 @PostMapping("/admin-login") public ModelAndView login(@RequestParam String email,@RequestParam String password,HttpSession session){Admin a=adminService.login(email,password); if(a==null)return new ModelAndView("redirect:/admin?error"); session.setAttribute("admin",a); return new ModelAndView("redirect:/admin-home");}
 @GetMapping("/admin-home") public ModelAndView dashboard(HttpSession s){if(s.getAttribute("admin")==null)return new ModelAndView("redirect:/admin"); ModelAndView m=new ModelAndView("admin_home");m.addObject("employeeCount",employeeService.getAllEmployees().size());m.addObject("departmentCount",departmentService.getAllDepartments().size());m.addObject("pendingCount",leaveService.countPending());return m;}
 @GetMapping("/admin-logout") public String logout(HttpSession s){s.removeAttribute("admin");return "redirect:/";}
}