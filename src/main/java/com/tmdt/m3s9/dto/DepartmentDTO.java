package com.tmdt.m3s9.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class DepartmentDTO {
    @NotBlank(message = "Department name is required")
    @Size(min = 5, max = 50, message = "Department name must be between 5 and 50 characters")
    private String name;

    @Size(max = 100, message = "Description must be less than 100 characters")
    private String description;
}
