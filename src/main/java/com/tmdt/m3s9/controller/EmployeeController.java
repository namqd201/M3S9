package com.tmdt.m3s9.controller;

import com.tmdt.m3s9.dto.EmployeeCreateDTO;
import com.tmdt.m3s9.model.Employee;
import com.tmdt.m3s9.response.ApiResponse;
import com.tmdt.m3s9.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ApiResponse<Employee> createEmployee(
            @Valid @RequestBody EmployeeCreateDTO dto) {

        Employee employee = employeeService.createEmployee(dto);

        return new ApiResponse<>(
                "SUCCESS",
                "Tạo nhân viên thành công",
                employee
        );
    }

    @PutMapping("/{id}/avatar")
    public ApiResponse<String> uploadAvatar(
            @PathVariable Long id,
            @RequestParam MultipartFile file) throws IOException {

        String avatarUrl = employeeService.uploadAvatar(id, file);

        return new ApiResponse<>(
                "SUCCESS",
                "Upload avatar thành công",
                avatarUrl
        );
    }
}
