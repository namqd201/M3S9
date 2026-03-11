package com.tmdt.m3s9.controller;

import com.tmdt.m3s9.dto.DepartmentDTO;
import com.tmdt.m3s9.model.Department;
import com.tmdt.m3s9.response.ApiResponse;
import com.tmdt.m3s9.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public ApiResponse<?> createDepartment(
            @Valid @RequestBody DepartmentDTO dto) {

        Department department = departmentService.createDepartment(dto);

        return new ApiResponse<>(
                "SUCCESS",
                "Tạo phòng ban thành công",
                department
        );
    }
}
