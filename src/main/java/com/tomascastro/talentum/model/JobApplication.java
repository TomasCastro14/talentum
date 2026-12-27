package com.tomascastro.talentum.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class JobApplication {
    private UUID id;
    private UUID candidateId;
    private UUID jobPostingId;
    private int score;
    private ApplicationSource source;
    private ApplicationStatus status;
    private Instant appliedAt;

    public JobApplication(UUID id, UUID candidateId, UUID jobPostingId, int score, ApplicationSource source, ApplicationStatus status, Instant appliedAt){
        this.id = Objects.requireNonNull(id, "id is required");
        this.candidateId = Objects.requireNonNull(candidateId, "recruiterId is required");
        this.jobPostingId = Objects.requireNonNull(jobPostingId, "jobPostingId is required");
        this.score = score;
        this.source = source;
        this.status = status;
        this.appliedAt = appliedAt;

    }

    public JobApplication create(UUID recuiterId, UUID jobPostingId, int score, ApplicationSource source, ApplicationStatus status, Instant appliedAt){
        return new JobApplication(UUID.randomUUID(), recuiterId, jobPostingId, score, source, ApplicationStatus.SUBMITTED, appliedAt);
    }

    public void changeStatus(ApplicationStatus status) {
        this.status = status;
    }
}
