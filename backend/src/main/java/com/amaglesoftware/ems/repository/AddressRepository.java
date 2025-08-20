package com.amaglesoftware.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.amaglesoftware.ems.entity.Address;
import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Integer> {
    List<Address> findByEmployeeId(Integer employeeId);
}
