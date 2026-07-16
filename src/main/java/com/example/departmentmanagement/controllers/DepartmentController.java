package com.example.departmentmanagement.controllers;

import com.example.departmentmanagement.models.dtos.req.DepartmentDTO;
import com.example.departmentmanagement.models.dtos.res.ApiResponse;
import com.example.departmentmanagement.models.services.IDepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/deparments")
public class DepartmentController {
    private final IDepartmentService departmentService;
    @PostMapping
    public ResponseEntity<?> addDepartment(@Valid @RequestBody DepartmentDTO dto) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .status("SUCCESS")
                        .message("Added Department Successfully")
                        .data(departmentService.addDepartment(dto))
                        .build()
        );
    }
}
