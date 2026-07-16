package com.example.departmentmanagement.models.services;

import com.example.departmentmanagement.models.dtos.req.DepartmentDTO;
import com.example.departmentmanagement.models.entities.Department;

public interface IDepartmentService {
    public Department addDepartment(DepartmentDTO dto);
}
