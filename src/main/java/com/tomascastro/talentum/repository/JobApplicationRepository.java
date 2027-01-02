package com.tomascastro.talentum.repository;

import com.tomascastro.talentum.model.JobApplication;

import java.util.List;
import java.util.UUID;

public interface JobApplicationRepository extends EntityRepository<JobApplication> {
    public List<JobApplication> findByCandidate(UUID candidateId);
    public List<JobApplication> findByJobPosting(UUID jobPostingId);
    public boolean exists(UUID candidateId, UUID jobPostingId);
}
