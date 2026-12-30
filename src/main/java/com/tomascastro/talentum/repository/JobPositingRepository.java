package com.tomascastro.talentum.repository;

import com.tomascastro.talentum.model.JobPosting;

import java.time.LocalDate;
import java.util.List;

public interface JobPositingRepository extends EntityRepository<JobPosting> {
    public List<JobPosting> findOpen(LocalDate today);
}
