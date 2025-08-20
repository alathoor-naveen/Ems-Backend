package com.amaglesoftware.ems.controller;

import com.amaglesoftware.ems.entity.Address;
import com.amaglesoftware.ems.service.AddressService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees/address")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @PostMapping
    public Address saveAddress(@RequestBody Address address) {
        return addressService.saveAddress(address);
    }

  
}
