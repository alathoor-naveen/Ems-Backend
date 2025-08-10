package com.amaglesoftware.ems.repository;

import com.amaglesoftware.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}