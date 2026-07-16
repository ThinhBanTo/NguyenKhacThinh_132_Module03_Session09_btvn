package com.example.departmentmanagement.models.repo;

import com.example.departmentmanagement.models.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEmployeeRepo extends JpaRepository<Employee, Long> {
    boolean existsByEmail(String email);
}
