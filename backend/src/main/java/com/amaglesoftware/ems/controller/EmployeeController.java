package com.amaglesoftware.ems.controller;

import com.amaglesoftware.ems.entity.Employee;
import com.amaglesoftware.ems.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/addEmployee")
    public ResponseEntity<String> addEmployee(@RequestBody Employee employee) {
        @SuppressWarnings("unused")
		Employee saved = employeeService.saveEmployee(employee);
        return ResponseEntity.ok("Employee added successfully");
    }
    
} 