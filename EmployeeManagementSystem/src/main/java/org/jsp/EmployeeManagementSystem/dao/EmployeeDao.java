package org.jsp.EmployeeManagementSystem.dao;

import java.util.List;
import java.util.Optional;
import org.jsp.EmployeeManagementSystem.dto.Employee;
import org.jsp.EmployeeManagementSystem.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDao {

    @Autowired
    private EmployeeRepository repo;

    public Employee save(Employee e) {
        return repo.save(e);
    }

    public Optional<Employee> findById(int id) {
        return repo.findById(id);
    }

    public List<Employee> findAll() {
        return repo.findAll();
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    public Optional<Employee> findByEmail(String email) {
        return repo.findByEmployeeEmail(email);
    }
}