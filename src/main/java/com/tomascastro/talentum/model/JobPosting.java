package com.tomascastro.talentum.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class JobPosting implements Identifiable {
    private final UUID id;
    private UUID recruiterId;
    private final String company;
    private String title;
    private String description;
    private String industry;
    private final String location;
    private WorkMode workMode;
    private Set<String> skills;
    private final LocalDate closingDate;
    private boolean closed;

    public JobPosting(UUID id, UUID recruiterId, String company, String title, String description, String industry, String location, WorkMode workMode, Set<String> skills, LocalDate closingDate, boolean closed) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.recruiterId = Objects.requireNonNull(recruiterId, "recuiter id is required");

        this.company = company;
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title is required");
        }
        this.title = title.trim();
        this.description = description;
        this.industry = industry;
        this.location = location;
        this.workMode = workMode;
        this.skills = Set.copyOf(skills);

        this.closingDate = Objects.requireNonNull(closingDate, "closing date is required");
        this.closed = closed;
    }

    public static JobPosting create(UUID recruiterId, String company, String title, String description, String industry, String location, WorkMode workMode, Set<String> skills, LocalDate closingDate) {
        return new JobPosting(UUID.randomUUID(), recruiterId, company, title, description, industry, location, workMode, skills, closingDate, false);
    }

    public boolean isOpen(LocalDate today) {
        if(closed) return false;
        if(today.isEqual(this.closingDate.plusDays(1)) || today.isAfter(this.closingDate)) { return false; }

        return true;
    }

    public void close(){
        closed = true;
    }

    @Override
    public UUID getId() {
        return this.id;
    }

    public UUID getRecruiterId() {
        return recruiterId;
    }

    public String getCompany() {
        return company;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getIndustry() {
        return industry;
    }

    public String getLocation() {
        return location;
    }

    public WorkMode getWorkMode() {
        return workMode;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public LocalDate getClosingDate() {
        return closingDate;
    }

    public boolean isClosed() {
        return closed;
    }
}
