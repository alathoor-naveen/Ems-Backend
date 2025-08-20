package com.amaglesoftware.ems.controller;

import com.amaglesoftware.ems.entity.BankDetails;
import com.amaglesoftware.ems.service.BankDetailsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees/bankdetails")
public class BankDetailsController {

    private final BankDetailsService service;

    public BankDetailsController(BankDetailsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BankDetails> create(@RequestBody BankDetails bankDetails) {
        return ResponseEntity.ok(service.saveBankDetails(bankDetails));
    }

  
}
