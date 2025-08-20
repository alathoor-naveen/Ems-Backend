package com.amaglesoftware.ems.controller;

import com.amaglesoftware.ems.entity.EmployeeDetails;
import com.amaglesoftware.ems.repository.EmployeeDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees/employeedetails")
public class EmployeeDetailsController {

    @Autowired
    private EmployeeDetailsRepository employeeDetailsRepository;

    // Create employee
    @PostMapping
    public ResponseEntity<EmployeeDetails> createEmployee(@RequestBody EmployeeDetails employee) {
        EmployeeDetails saved = employeeDetailsRepository.save(employee);
        return ResponseEntity.ok(saved);
    }

   

}
