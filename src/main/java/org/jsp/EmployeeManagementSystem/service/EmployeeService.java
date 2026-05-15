package org.jsp.EmployeeManagementSystem.service;

import java.util.List;

import org.jsp.EmployeeManagementSystem.dao.EmployeeDao;
import org.jsp.EmployeeManagementSystem.dto.Department;
import org.jsp.EmployeeManagementSystem.dto.Employee;
import org.jsp.EmployeeManagementSystem.exception.EmployeeNotFoundException;
import org.jsp.EmployeeManagementSystem.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeDao dao;

    @Autowired
    private DepartmentRepository departmentRepo;

    public Employee save(Employee e, int departmentId) {

        Department d = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        e.setDepartment(d); // 🔥 FIX FK ISSUE

        return dao.save(e);
    }

    public Employee findById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
    }

    public List<Employee> findAll() {
        return dao.findAll();
    }

    public void delete(int id) {
        dao.delete(id);
    }

    public String login(String email, String password) {

        return dao.findByEmail(email)
                .map(emp -> emp.getEmployeePassword().equals(password)
                        ? "Login Successful"
                        : "Invalid Password")
                .orElse("Email Not Found");
    }
    
    public Employee update(Employee e) {
        return dao.save(e);
    }
}