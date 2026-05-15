package org.jsp.EmployeeManagementSystem.repository;

import java.util.Optional;
import org.jsp.EmployeeManagementSystem.dto.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    Optional<Employee> findByEmployeeEmail(String employeeEmail);
}