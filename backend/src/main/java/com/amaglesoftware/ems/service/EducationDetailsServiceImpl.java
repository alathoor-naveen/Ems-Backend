package com.amaglesoftware.ems.service;

import com.amaglesoftware.ems.entity.EducationDetails;
import com.amaglesoftware.ems.repository.EducationDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class EducationDetailsServiceImpl implements EducationDetailsService {

    private final EducationDetailsRepository repository;

    public EducationDetailsServiceImpl(EducationDetailsRepository repository) {
        this.repository = repository;
    }

    @Override
    public EducationDetails saveEducation(EducationDetails educationDetails) {
        return repository.save(educationDetails);
    }

   
}
