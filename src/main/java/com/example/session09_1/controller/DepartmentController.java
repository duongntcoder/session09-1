package com.example.session09_1.controller;

import com.example.session09_1.dto.DepartmentDTO;
import com.example.session09_1.entity.Department;
import com.example.session09_1.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public Department createDepartment(@Valid @RequestBody DepartmentDTO dto) {
        return departmentService.createDepartment(dto);
    }
}