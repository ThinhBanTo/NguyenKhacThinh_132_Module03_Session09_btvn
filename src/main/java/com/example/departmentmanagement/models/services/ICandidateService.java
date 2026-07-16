package com.example.departmentmanagement.models.services;

import com.example.departmentmanagement.models.dtos.req.CandidateApplyDTO;
import com.example.departmentmanagement.models.entities.Candidate;

public interface ICandidateService {
    Candidate createCandidate(CandidateApplyDTO dto);
}
