package com.tomascastro.talentum.persistence.json;

import com.tomascastro.talentum.model.Identifiable;
import com.tomascastro.talentum.model.JobApplication;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class JsonJobApplicationRepository extends JsonRepository {
    @Override
    public Identifiable save(Identifiable item) {
        return null;
    }

    @Override
    public Optional findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<JobApplication> findAll() {
        return List.of();
    }

    @Override
    public void deleteById(UUID id) {

    }
}
