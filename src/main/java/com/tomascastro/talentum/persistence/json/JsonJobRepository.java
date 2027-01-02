package com.tomascastro.talentum.persistence.json;

import com.tomascastro.talentum.model.JobPosting;
import com.tomascastro.talentum.repository.JobPostingRepository;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public class JsonJobRepository extends JsonRepository<JobPosting> implements JobPostingRepository {

    public JsonJobRepository(Path file, ObjectMapper mapper) {
        super(file, mapper, JobPosting[].class);
    }

    @Override
    public List<JobPosting> findOpen(LocalDate today) {
        return findAll().stream()
                .filter(job -> job.isOpen(today))
                .toList();
    }
}
