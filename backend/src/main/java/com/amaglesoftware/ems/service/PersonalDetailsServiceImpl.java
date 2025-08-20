package com.amaglesoftware.ems.service;

import com.amaglesoftware.ems.entity.PersonalDetails;
import com.amaglesoftware.ems.repository.PersonalDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class PersonalDetailsServiceImpl implements PersonalDetailsService {

    private final PersonalDetailsRepository repository;

    public PersonalDetailsServiceImpl(PersonalDetailsRepository repository) {
        this.repository = repository;
    }

    @Override
    public PersonalDetails createPersonalDetails(PersonalDetails details) {
        return repository.save(details);
    }


}
