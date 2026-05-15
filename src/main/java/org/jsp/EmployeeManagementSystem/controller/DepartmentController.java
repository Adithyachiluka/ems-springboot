package org.jsp.EmployeeManagementSystem.controller;

import java.util.List;
import org.jsp.EmployeeManagementSystem.dto.Department;
import org.jsp.EmployeeManagementSystem.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @PostMapping
    public Department save(@RequestBody Department d) {
        return service.save(d);
    }

    @GetMapping("/{id}")
    public Department find(@PathVariable int id) {
        return service.findById(id);
    }

    @GetMapping
    public List<Department> all() {
        return service.findAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Deleted department " + id;
    }
}