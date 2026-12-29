package com.tomascastro.talentum.persistence.json;

import com.tomascastro.talentum.repository.EntityRepository;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public abstract class JsonRepository<T> implements EntityRepository {
    private Path file;
    private ObjectMapper mapper = new ObjectMapper();

    public T save(T item){
        return item;
    }

    public Optional<T> findById(UUID id){
        return findById(id);
    }

    public List<T> findAll(){
        return List.of();
    }

    public void deleteById(UUID id){}

    private List<T> read(){
        return List.of();
    }

    private void write(List<T> list){}
}
