package com.tomascastro.talentum.persistence.json;

import com.tomascastro.talentum.model.Identifiable;
import com.tomascastro.talentum.repository.EntityRepository;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public abstract class JsonRepository<T extends Identifiable> implements EntityRepository<T> {
    private Path file;
    private ObjectMapper mapper = new ObjectMapper();

    protected JsonRepository(Path file, ObjectMapper mapper, Class<T[]> arrayType){
        this.file = file;
        this.mapper = mapper;
    }

    public T save(T entity) {
        return entity;
    }

    public Optional<T> findById(UUID id) {
        return null;
    }

    public List<T> findAll(){
        return List.of();
    }

    public void deleteById(UUID id) {

    }

    private List<T> read(){
        return List.of();
    }

    private void write(List<T> entities) {

    }

}
