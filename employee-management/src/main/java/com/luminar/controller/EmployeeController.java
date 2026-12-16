package com.luminar.controller;

import com.luminar.entity.Employee;
import com.luminar.service.DepartmentService;
import com.luminar.service.EmployeeService;
import com.luminar.service.LeaveService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EmployeeController {
    @Autowired private EmployeeService service;
    @Autowired private DepartmentService departments;
    @Autowired private LeaveService leaves;

    @GetMapping("/employees")
    public ModelAndView list(@RequestParam(required = false) String keyword, HttpSession session) {
        if (session.getAttribute("admin") == null) return new ModelAndView("redirect:/admin");
        ModelAndView model = new ModelAndView("employees");
        model.addObject("employees", keyword == null || keyword.isBlank()
                ? service.getAllEmployees() : service.search(keyword));
        model.addObject("keyword", keyword);
        return model;
    }

    @GetMapping("/add-employee")
    public ModelAndView add(HttpSession session) {
        if (session.getAttribute("admin") == null) return new ModelAndView("redirect:/admin");
        ModelAndView model = new ModelAndView("add_employee");
        model.addObject("employee", new Employee());
        model.addObject("departments", departments.getAllDepartments());
        return model;
    }

    @GetMapping("/employee-update/{id}")
    public ModelAndView edit(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("admin") == null) return new ModelAndView("redirect:/admin");
        ModelAndView model = new ModelAndView("add_employee");
        model.addObject("employee", service.getEmployeeById(id));
        model.addObject("departments", departments.getAllDepartments());
        return model;
    }

    @PostMapping("/save-employee")
    public String save(@ModelAttribute Employee employee,
                       @RequestParam Integer departmentId,
                       HttpSession session,
                       RedirectAttributes redirectAttributes) {
        if (session.getAttribute("admin") == null) return "redirect:/admin";

        // Check duplicate email, while allowing an employee to keep their own email when editing.
        Employee existing = service.findByEmail(employee.getEmail());
        if (existing != null && !existing.getEmployeeId().equals(employee.getEmployeeId())) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "An employee with this email address already exists. Please use another email.");
            return employee.getEmployeeId() == null ? "redirect:/add-employee"
                    : "redirect:/employee-update/" + employee.getEmployeeId();
        }

        try {
            employee.setDepartment(departments.getDepartmentById(departmentId));
            service.saveEmployee(employee);
            redirectAttributes.addFlashAttribute("successMessage", "Employee details saved successfully.");
            return "redirect:/employees";
        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "This email address is already registered. Please use a different email.");
            return employee.getEmployeeId() == null ? "redirect:/add-employee"
                    : "redirect:/employee-update/" + employee.getEmployeeId();
        }
    }

    @GetMapping("/employee-delete/{id}")
    public String delete(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("admin") == null) return "redirect:/admin";
        Employee employee = service.getEmployeeById(id);
        if (employee != null) leaves.deleteByEmployee(employee);
        service.deleteEmployee(id);
        return "redirect:/employees";
    }

    @GetMapping("/employee-details/{id}")
    public ModelAndView details(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("admin") == null) return new ModelAndView("redirect:/admin");
        Employee employee = service.getEmployeeById(id);
        ModelAndView model = new ModelAndView("employee_details");
        model.addObject("employee", employee);
        model.addObject("leaves", leaves.getEmployeeLeaves(employee));
        return model;
    }
}
