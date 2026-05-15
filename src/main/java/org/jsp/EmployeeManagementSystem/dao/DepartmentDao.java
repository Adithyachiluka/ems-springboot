package org.jsp.EmployeeManagementSystem.dao;

import java.util.List;
import java.util.Optional;
import org.jsp.EmployeeManagementSystem.dto.Department;
import org.jsp.EmployeeManagementSystem.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentDao {

    @Autowired
    private DepartmentRepository repo;

    public Department save(Department d) {
        return repo.save(d);
    }

    public Optional<Department> findById(int id) {
        return repo.findById(id);
    }

    public List<Department> findAll() {
        return repo.findAll();
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}