package com.amaglesoftware.ems.repository;

import com.amaglesoftware.ems.entity.EducationDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducationDetailsRepository extends JpaRepository<EducationDetails, Integer> {
    List<EducationDetails> findByEmployeeId(Integer employeeId);
}
