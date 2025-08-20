package com.amaglesoftware.ems.repository;

import com.amaglesoftware.ems.entity.EmployeeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeDetailsRepository extends JpaRepository<EmployeeDetails, Integer> {
    EmployeeDetails findByEmployeeCode(String employeeCode);
}
