package com.example.departmentmanagement.models.services.impl;

import com.example.departmentmanagement.exceptions.DuplicateResourceException;
import com.example.departmentmanagement.exceptions.FileErrorException;
import com.example.departmentmanagement.exceptions.ResourceNotFoundException;
import com.example.departmentmanagement.models.dtos.req.EmployeeCreateDTO;
import com.example.departmentmanagement.models.entities.Department;
import com.example.departmentmanagement.models.entities.Employee;
import com.example.departmentmanagement.models.repo.IDepartmentRepo;
import com.example.departmentmanagement.models.repo.IEmployeeRepo;
import com.example.departmentmanagement.models.services.IEmployeeService;
import com.example.departmentmanagement.models.services.uploads.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@RequiredArgsConstructor
@Service
public class EmployeeServiceImpl implements IEmployeeService {
    private final IEmployeeRepo employeeRepo;
    private final IDepartmentRepo departmentRepo;
    private final UploadService uploadService;

    @Override
    public Employee addEmployee(EmployeeCreateDTO dto) {
        Department department = departmentRepo.findById(dto.getDepartmentId()).orElseThrow(()-> new ResourceNotFoundException("Phòng ban không tồn tại"));
        MultipartFile avatarFile = dto.getAvatarFile();
        if (avatarFile.getSize() >= 2*1024*1024) throw new FileErrorException("File phải < 2MB");
        Employee employee = Employee.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .salary(dto.getSalary())
                .department(department)
                .phone(dto.getPhone())
                .avatarUrl(uploadService.uploadFileToServer(avatarFile))
                .build();
        if (employeeRepo.existsByEmail(employee.getEmail())) throw new DuplicateResourceException("Email đã được sử dụng");
        return employeeRepo.save(employee);
    }
}
