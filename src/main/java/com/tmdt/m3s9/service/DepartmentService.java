package com.tmdt.m3s9.service;

import com.tmdt.m3s9.dto.DepartmentDTO;
import com.tmdt.m3s9.model.Department;
import com.tmdt.m3s9.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public Department createDepartment(DepartmentDTO dto) {

        Department department = new Department(
                dto.getName(),
                dto.getDescription()
        );

        return departmentRepository.save(department);
    }
}
