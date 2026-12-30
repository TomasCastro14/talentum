package com.tomascastro.talentum.repository;

import com.tomascastro.talentum.model.Identifiable;
import com.tomascastro.talentum.model.User;

import java.util.Optional;

public interface UserRepository extends EntityRepository<User> {
    public Optional<User> findByEmail(String email);
}
