package com.tomascastro.talentum.persistence.json;

import com.tomascastro.talentum.model.User;
import com.tomascastro.talentum.repository.UserRepository;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.Optional;
import java.util.UUID;

public class JsonUserRepository extends JsonRepository<User> implements UserRepository {

    public JsonUserRepository(Path file, ObjectMapper mapper) {
        super(file, mapper, User[].class);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return findAll().stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
}
