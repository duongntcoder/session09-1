package com.example.session09_1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DepartmentDTO {

    @NotBlank(message = "Department name is required")
    @Size(min = 5, max = 50, message = "Department name must be between 5 and 50 characters")
    private String name;

    @Size(max = 100, message = "Description must not exceed 100 characters")
    private String description;

    public DepartmentDTO() {
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}