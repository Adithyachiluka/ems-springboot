package org.jsp.EmployeeManagementSystem.service;

import java.util.List;
import org.jsp.EmployeeManagementSystem.dao.DepartmentDao;
import org.jsp.EmployeeManagementSystem.dto.Department;
import org.jsp.EmployeeManagementSystem.exception.DepartmentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentDao dao;

    public Department save(Department d) {
        return dao.save(d);
    }

    public Department findById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found"));
    }

    public List<Department> findAll() {
        return dao.findAll();
    }

    public void delete(int id) {
        dao.delete(id);
    }
}