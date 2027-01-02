package com.tomascastro.talentum.persistence.json;

import com.tomascastro.talentum.model.Identifiable;
import com.tomascastro.talentum.repository.EntityRepository;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public abstract class JsonRepository<T extends Identifiable> implements EntityRepository<T> {
    private Path file;
    private ObjectMapper mapper;
    private final Class<T[]> arrayType;

    protected JsonRepository(Path file, ObjectMapper mapper, Class<T[]> arrayType){
        this.file = file;
        this.mapper = mapper;
        this.arrayType = arrayType;
    }

    public T save(T entity) {
        List<T> notes = read();

        Optional<T> existing = findById(entity.getId());

        if(existing.isPresent()) deleteById(existing.get().getId());

        notes.add(entity);
        write(notes);

        return entity;
    }

    public Optional<T> findById(UUID id) {
        List<T> notes = read();

        return notes.stream()
                .filter(note -> note.getId().equals(id))
                .findFirst();
    }

    public List<T> findAll(){
        return read();
    }

    public void deleteById(UUID id) {
        List<T> notes = read();
        notes.removeIf(note -> note.getId().equals(id));
        write(notes);
    }

    private List<T> read(){
        if(!Files.exists(file)){
            return new ArrayList<>();
        }
        T[] notes = mapper.readValue(file.toFile(), arrayType);
        return new ArrayList<>(List.of(notes));
    }

    private void write(List<T> entities) {
        try{
            Files.createDirectories(file.toAbsolutePath().getParent());

        } catch (IOException e) {
            throw new UncheckedIOException("cannot create data folder", e);
        }
        mapper.writeValue(file.toFile(), entities);
    }

}
