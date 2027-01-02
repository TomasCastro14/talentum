package com.tomascastro.talentum.persistence.json;

import com.tomascastro.talentum.model.JobApplication;
import com.tomascastro.talentum.repository.JobApplicationRepository;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

public class JsonJobApplicationRepository extends JsonRepository<JobApplication> implements JobApplicationRepository {

    public JsonJobApplicationRepository(Path file, ObjectMapper mapper) {
        super(file, mapper, JobApplication[].class);
    }

    @Override
    public List<JobApplication> findByCandidate(UUID candidateId) {
        return findAll().stream()
                .filter(application -> application.getCandidateId().equals(candidateId))
                .toList();
    }

    @Override
    public List<JobApplication> findByJobPosting(UUID jobPostingId) {
        return findAll().stream()
                .filter(application -> application.getJobPostingId().equals(jobPostingId))
                .toList();
    }

    @Override
    public boolean exists(UUID candidateId, UUID jobPostingId) {
        return findAll().stream()
                .anyMatch(application ->
                        application.getCandidateId().equals(candidateId) &&
                                application.getJobPostingId().equals(jobPostingId)
                );
    }
}
