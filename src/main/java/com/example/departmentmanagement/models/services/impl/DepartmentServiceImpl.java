package com.example.departmentmanagement.models.services.impl;

import com.example.departmentmanagement.models.dtos.req.DepartmentDTO;
import com.example.departmentmanagement.models.entities.Department;
import com.example.departmentmanagement.models.repo.IDepartmentRepo;
import com.example.departmentmanagement.models.services.IDepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class DepartmentServiceImpl implements IDepartmentService {
    private final IDepartmentRepo departmentRepo;
    @Override
    public Department addDepartment(DepartmentDTO dto) {
        Department department = Department.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
        return departmentRepo.save(department);
    }
}
