package com.tomascastro.talentum.repository;

import com.tomascastro.talentum.model.JobPosting;

import java.time.LocalDate;
import java.util.List;

public interface JobPositingRepository {
    public List<JobPosting> findOpen(LocalDate today);
}
