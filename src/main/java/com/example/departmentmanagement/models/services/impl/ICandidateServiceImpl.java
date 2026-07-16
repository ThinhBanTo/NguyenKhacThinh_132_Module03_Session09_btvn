package com.example.departmentmanagement.models.services.impl;

import com.example.departmentmanagement.models.dtos.req.CandidateApplyDTO;
import com.example.departmentmanagement.models.entities.Candidate;
import com.example.departmentmanagement.models.repo.ICandidateRepo;
import com.example.departmentmanagement.models.services.ICandidateService;
import com.example.departmentmanagement.models.services.uploads.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ICandidateServiceImpl implements ICandidateService {
    private final ICandidateRepo  candidateRepo;
    private final UploadService uploadService;

    @Override
    public Candidate createCandidate(CandidateApplyDTO dto) {
        Candidate candidate = Candidate.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .cvUrl(uploadService.uploadFileToCloudinary(dto.getCvFile()))
                .build();
        return candidateRepo.save(candidate);
    }
}
