package com.example.departmentmanagement.models.services;

import com.example.departmentmanagement.models.dtos.req.EmployeeCreateDTO;
import com.example.departmentmanagement.models.entities.Employee;

public interface IEmployeeService {
    public Employee addEmployee(EmployeeCreateDTO dto);
}
