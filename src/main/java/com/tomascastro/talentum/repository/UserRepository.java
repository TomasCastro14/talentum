package com.tomascastro.talentum.repository;

import com.tomascastro.talentum.model.User;

import java.util.Optional;

public interface UserRepository {
    public Optional<User> findByUsername(String username);
}
