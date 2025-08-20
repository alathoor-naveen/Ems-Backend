package com.amaglesoftware.ems.service;

import com.amaglesoftware.ems.entity.BankDetails;
import com.amaglesoftware.ems.repository.BankDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class BankDetailsServiceImpl implements BankDetailsService {

    private final BankDetailsRepository repository;

    public BankDetailsServiceImpl(BankDetailsRepository repository) {
        this.repository = repository;
    }

    @Override
    public BankDetails saveBankDetails(BankDetails bankDetails) {
        return repository.save(bankDetails);
    }

   
}
