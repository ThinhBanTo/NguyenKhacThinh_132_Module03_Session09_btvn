package com.example.departmentmanagement.controllers;

import com.example.departmentmanagement.models.dtos.req.CandidateApplyDTO;
import com.example.departmentmanagement.models.dtos.res.ApiResponse;
import com.example.departmentmanagement.models.entities.Candidate;
import com.example.departmentmanagement.models.services.ICandidateService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.internal.constraintvalidators.bv.time.past.AbstractPastInstantBasedValidator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/candidates")
public class CandidateController {
    private final ICandidateService candidateService;
    @PostMapping("/apply")
    @Transactional
    public ResponseEntity<?> addCandidate(@Valid @ModelAttribute CandidateApplyDTO dto) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .status("SUCCESS")
                        .message("Added Candidate Successfully")
                        .data(candidateService.createCandidate(dto))
                        .build()
        );
    }
}
