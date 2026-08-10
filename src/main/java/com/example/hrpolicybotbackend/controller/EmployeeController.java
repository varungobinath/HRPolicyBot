package com.example.hrpolicybotbackend.controller;

import com.example.hrpolicybotbackend.entity.Employee;
import com.example.hrpolicybotbackend.exception.UserNotFoundException;
import com.example.hrpolicybotbackend.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> emp) {
        Employee employee = new Employee(
                emp.get("firstname"),
                emp.get("lastname"),
                emp.get("username"),
                emp.get("password")
        );

        employeeRepository.save(employee);

        return ResponseEntity.ok("Employee Added Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> user){
        String username = user.get("username");
        String password = user.get("password");
        Employee employee = employeeRepository.getEmployeeByUsernameAndPassword(username, password);

        if (employee == null) {
            throw new UserNotFoundException("Invalid username or password");
        }

        return ResponseEntity.ok(employee.getId());
    }


}
