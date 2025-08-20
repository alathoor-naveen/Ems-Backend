package com.amaglesoftware.ems.service;

import com.amaglesoftware.ems.entity.EmployeeDetails;
import com.amaglesoftware.ems.repository.EmployeeDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeDetailsServiceImpl implements EmployeeDetailsService {

    @Autowired
    private EmployeeDetailsRepository employeeDetailsRepository;

    @Override
    public EmployeeDetails createEmployee(EmployeeDetails employee) {
        return employeeDetailsRepository.save(employee);
    }

   
}
