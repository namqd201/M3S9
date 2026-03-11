package com.tmdt.m3s9.service;

import com.tmdt.m3s9.dto.EmployeeCreateDTO;
import com.tmdt.m3s9.exception.DuplicateResourceException;
import com.tmdt.m3s9.exception.InvalidFileException;
import com.tmdt.m3s9.exception.ResourceNotFoundException;
import com.tmdt.m3s9.model.Department;
import com.tmdt.m3s9.model.Employee;
import com.tmdt.m3s9.repository.DepartmentRepository;
import com.tmdt.m3s9.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public Employee createEmployee(EmployeeCreateDTO dto) {

        // 1. kiểm tra phòng ban tồn tại
        Department department = departmentRepository
                .findById(dto.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Phòng ban không tồn tại")
                );

        // 2. kiểm tra email trùng
        if (employeeRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email đã được sử dụng");
        }

        // 3. tạo employee
        Employee employee = new Employee(
                dto.getFullName(),
                dto.getEmail(),
                dto.getPhone(),
                dto.getSalary(),
                department
        );

        return employeeRepository.save(employee);
    }

    // Upload file
    public String uploadAvatar(Long employeeId, MultipartFile file) throws IOException {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Nhân viên không tồn tại")
                );

        // 1. validate size < 2MB
        if (file.getSize() > 2 * 1024 * 1024) {
            throw new InvalidFileException("File vượt quá kích thước 2MB");
        }

        // 2. validate extension
        String fileName = file.getOriginalFilename();

        if (fileName == null ||
                !(fileName.endsWith(".jpg")
                        || fileName.endsWith(".png")
                        || fileName.endsWith(".jpeg"))) {

            throw new InvalidFileException("Định dạng file không hợp lệ");
        }

        // 3. tạo thư mục uploads nếu chưa có
        String uploadDir = "uploads/";

        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // 4. tạo tên file unique
        String newFileName = System.currentTimeMillis() + "_" + fileName;

        Path filePath = Paths.get(uploadDir + newFileName);

        // 5. lưu file
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // 6. update DB
        employee.setAvatarUrl("/uploads/" + newFileName);
        employeeRepository.save(employee);

        return employee.getAvatarUrl();
    }
}
