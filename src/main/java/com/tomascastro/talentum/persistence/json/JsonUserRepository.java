package com.tomascastro.talentum.persistence.json;

import com.tomascastro.talentum.model.Identifiable;
import com.tomascastro.talentum.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class JsonUserRepository extends JsonRepository {
    @Override
    public Identifiable save(Identifiable item) {
        return null;
    }

    @Override
    public Optional findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public void deleteById(UUID id) {

    }
}
