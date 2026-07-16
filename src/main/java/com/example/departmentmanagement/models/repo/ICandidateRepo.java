package com.example.departmentmanagement.models.repo;

import com.example.departmentmanagement.models.entities.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICandidateRepo extends JpaRepository<Candidate, Long> {
}
