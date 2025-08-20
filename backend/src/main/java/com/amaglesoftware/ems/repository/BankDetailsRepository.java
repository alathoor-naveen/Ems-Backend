package com.amaglesoftware.ems.repository;

import com.amaglesoftware.ems.entity.BankDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankDetailsRepository extends JpaRepository<BankDetails, Integer> {
    BankDetails findByEmployeeId(Integer employeeId);
}
