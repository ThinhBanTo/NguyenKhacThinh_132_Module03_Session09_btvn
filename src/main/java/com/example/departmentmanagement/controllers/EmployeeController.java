package com.example.departmentmanagement.controllers;

import com.example.departmentmanagement.models.dtos.req.EmployeeCreateDTO;
import com.example.departmentmanagement.models.dtos.res.ApiResponse;
import com.example.departmentmanagement.models.entities.Employee;
import com.example.departmentmanagement.models.services.IEmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private final IEmployeeService employeeService;
    @PostMapping
    public ResponseEntity<?> addEmployee(@Valid @ModelAttribute EmployeeCreateDTO dto) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .status("SUCCESS")
                        .message("Added Employee Successfully")
                        .data(employeeService.addEmployee(dto))
                        .build()
        );
    }
}
