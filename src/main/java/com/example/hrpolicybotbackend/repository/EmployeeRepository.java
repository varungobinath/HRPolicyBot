package com.example.hrpolicybotbackend.repository;

import com.example.hrpolicybotbackend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Employee getEmployeeByUsernameAndPassword(String username, String password);
}
