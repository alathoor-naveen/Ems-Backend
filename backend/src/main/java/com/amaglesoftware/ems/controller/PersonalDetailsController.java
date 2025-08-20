package com.amaglesoftware.ems.controller;

import com.amaglesoftware.ems.entity.PersonalDetails;
import com.amaglesoftware.ems.service.PersonalDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees/personaldetails")
public class PersonalDetailsController {

    private final PersonalDetailsService service;

    public PersonalDetailsController(PersonalDetailsService service) {
        this.service = service;
    }

    @PostMapping
    public PersonalDetails create(@RequestBody PersonalDetails details) {
        return service.createPersonalDetails(details);
    }

}
