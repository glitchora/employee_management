package com.luminar.controller;
import jakarta.servlet.http.HttpSession; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Controller; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.ModelAndView;
import com.luminar.entity.Department; import com.luminar.service.DepartmentService;
@Controller public class DepartmentController {
 @Autowired private DepartmentService service;
 @GetMapping("/departments") public ModelAndView list(HttpSession s){if(s.getAttribute("admin")==null)return new ModelAndView("redirect:/admin");ModelAndView m=new ModelAndView("departments");m.addObject("departments",service.getAllDepartments());return m;}
 @GetMapping("/add-department") public ModelAndView add(HttpSession s){if(s.getAttribute("admin")==null)return new ModelAndView("redirect:/admin");ModelAndView m=new ModelAndView("add_department");m.addObject("department",new Department());return m;}
 @GetMapping("/department-update/{id}") public ModelAndView edit(@PathVariable Integer id,HttpSession s){if(s.getAttribute("admin")==null)return new ModelAndView("redirect:/admin");ModelAndView m=new ModelAndView("add_department");m.addObject("department",service.getDepartmentById(id));return m;}
 @PostMapping("/save-department") public String save(@ModelAttribute Department department,HttpSession s){if(s.getAttribute("admin")==null)return "redirect:/admin";service.saveDepartment(department);return "redirect:/departments";}
 @GetMapping("/department-delete/{id}") public String delete(@PathVariable Integer id,HttpSession s){if(s.getAttribute("admin")==null)return "redirect:/admin";try{service.deleteDepartment(id);return "redirect:/departments";}catch(Exception e){return "redirect:/departments?error";}}
}