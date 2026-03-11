package com.tmdt.m3s9.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EmployeeCreateDTO {
    @NotBlank(message = "Tên nhân viên không được để trống")
    private String fullName;

    @Email(message = "Email không đúng định dạng")
    @NotBlank(message = "Email không được để trống")
    private String email;

    @Pattern(
            regexp = "^(03|05|07|08|09)[0-9]{8}$",
            message = "Số điện thoại phải là số VN hợp lệ (10 số)"
    )
    private String phone;

    @Min(value = 5000000, message = "Lương tối thiểu phải là 5 triệu")
    private Long salary;

    @NotNull(message = "Phòng ban không được để trống")
    private Long departmentId;
}
