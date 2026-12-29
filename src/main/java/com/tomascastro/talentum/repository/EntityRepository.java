package com.tomascastro.talentum.repository;

import com.tomascastro.talentum.model.Identifiable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EntityRepository <T extends Identifiable> {
    public T save(T item);
    public Optional<T> findById(UUID id);
    public List<T> findAll();
    public void deleteById(UUID id);
}
