package com.tmdt.m3s9.repository;

import com.tmdt.m3s9.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
