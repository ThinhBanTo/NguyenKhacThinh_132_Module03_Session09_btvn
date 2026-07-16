package com.example.departmentmanagement.models.repo;

import com.example.departmentmanagement.models.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDepartmentRepo extends JpaRepository<Department,Long> {
}
