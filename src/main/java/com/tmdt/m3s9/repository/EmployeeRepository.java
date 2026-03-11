package com.tmdt.m3s9.repository;

import com.tmdt.m3s9.model.Department;
import com.tmdt.m3s9.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByEmail(String email);
}
