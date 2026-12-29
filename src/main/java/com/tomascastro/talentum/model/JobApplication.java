package com.tomascastro.talentum.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class JobApplication implements Identifiable {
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
        this.source = Objects.requireNonNull(source, "source is required");
        this.status = Objects.requireNonNull(status, "status is required");
        this.appliedAt = Objects.requireNonNull(appliedAt, "appliedAt is required");
    }

    public static JobApplication create(UUID candidateId, UUID jobPostingId, int score, ApplicationSource source, Instant appliedAt){
        return new JobApplication(UUID.randomUUID(), candidateId, jobPostingId, score, source, ApplicationStatus.SUBMITTED, appliedAt);
    }

    public void changeStatus(ApplicationStatus status) {
        Objects.requireNonNull(status, "new status is required");
        if (!this.status.canChangeStatus(status)) {
            throw new IllegalStateException("status cannot change from " + this.status + " to " + status);
        }

        this.status = status;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public UUID getCandidateId() {
        return candidateId;
    }

    public UUID getJobPostingId() {
        return jobPostingId;
    }

    public int getScore() {
        return score;
    }

    public ApplicationSource getSource() {
        return source;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public Instant getAppliedAt() {
        return appliedAt;
    }
}
