package com.tomascastro.talentum.persistence.json;

import com.tomascastro.talentum.model.Identifiable;
import com.tomascastro.talentum.model.JobPosting;
import com.tomascastro.talentum.repository.JobPositingRepository;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class JsonJobRepository extends JsonRepository<JobPosting> implements JobPositingRepository {

    public JsonJobRepository(Path file, ObjectMapper mapper) {
        super(file, mapper, JobPosting[].class);
    }

    @Override
    public List<JobPosting> findOpen(LocalDate today) {
        return List.of();
    }
}
