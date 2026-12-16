package com.luminar.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.luminar.entity.Employee;
import com.luminar.service.EmployeeService;

@Controller
public class EmployeePortalController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/employee-login")
    public String loginPage() {
        return "employee_login";
    }

    @PostMapping("/employee-login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session) {

        Employee employee = service.login(email, password);

        if (employee == null) {
            return "redirect:/employee-login?error";
        }

        session.setAttribute("employee", employee);
        return "redirect:/employee-home";
    }

    @GetMapping("/employee-home")
    public ModelAndView home(HttpSession session) {

        if (session.getAttribute("employee") == null) {
            return new ModelAndView("redirect:/employee-login");
        }

        Employee loggedInEmployee = (Employee) session.getAttribute("employee");
        Employee employee = service.getEmployeeById(loggedInEmployee.getEmployeeId());

        if (employee == null) {
            session.removeAttribute("employee");
            return new ModelAndView("redirect:/employee-login?error");
        }

        session.setAttribute("employee", employee);

        ModelAndView modelAndView = new ModelAndView("employee_home");
        modelAndView.addObject("employee", employee);
        return modelAndView;
    }

    @GetMapping("/employee-logout")
    public String logout(HttpSession session) {
        session.removeAttribute("employee");
        return "redirect:/";
    }
}
