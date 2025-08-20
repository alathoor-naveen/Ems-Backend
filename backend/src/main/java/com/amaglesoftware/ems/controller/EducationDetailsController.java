package com.amaglesoftware.ems.controller;

import com.amaglesoftware.ems.entity.EducationDetails;
import com.amaglesoftware.ems.service.EducationDetailsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees/educationdetails")
public class EducationDetailsController {

    private final EducationDetailsService service;

    public EducationDetailsController(EducationDetailsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EducationDetails> create(@RequestBody EducationDetails educationDetails) {
        return ResponseEntity.ok(service.saveEducation(educationDetails));
    }

   
}
