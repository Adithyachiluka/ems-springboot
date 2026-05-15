package org.jsp.EmployeeManagementSystem.controller;

import java.util.List;

import org.jsp.EmployeeManagementSystem.dto.Employee;
import org.jsp.EmployeeManagementSystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/saveemployee")
    public Employee save(@RequestBody Employee e,
                         @RequestParam int departmentId) {

        return service.save(e, departmentId);
    }

    @GetMapping("/findemployee")
    public Employee find(@RequestParam int id) {
        return service.findById(id);
    }

    @GetMapping("/findallemployees")
    public List<Employee> all() {
        return service.findAll();
    }

    @DeleteMapping("/deleteemployee")
    public String delete(@RequestParam int id) {
        service.delete(id);
        return "Deleted " + id;
    }
    
    
    
    @PutMapping("/updateemployee")
    public Employee updateEmployee(@RequestBody Employee e) {
        return service.update(e);
    }
    
    @GetMapping("/login/{email}/{password}")
    public String login(@PathVariable String email,
                        @PathVariable String password) {
        return service.login(email, password);
    }
}