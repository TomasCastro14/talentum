package com.tomascastro.talentum.persistence;

import com.tomascastro.talentum.model.Role;
import com.tomascastro.talentum.model.User;
import com.tomascastro.talentum.persistence.json.JsonRepository;
import com.tomascastro.talentum.persistence.json.JsonUserRepository;
import com.tomascastro.talentum.repository.EntityRepository;
import com.tomascastro.talentum.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class UserPersistenceTest {

    @TempDir
    public Path temp;
    private UserRepository repository;
    private User userOne;
    private User userTwo;

    @BeforeEach
    void setUp() {
        repository = new JsonUserRepository(
                temp.resolve("users.json"),
                new ObjectMapper()
        );

        userOne = User.create(
                "John",
                "Doe",
                "johndoe@example.com",
                Role.CANDIDATE
        );

        userTwo = User.create(
                "Jane",
                "Roe",
                "janeroe@example.com",
                Role.RECRUITER
        );
    }

    @Test
    void saveUserTest(){
        repository.save(userOne);

        Optional<User> result = repository.findById(userOne.getId());

        assertTrue(result.isPresent());
        assertEquals(userOne.getEmail(), result.get().getEmail());
    }

    @Test
    void deleteByIdTest() {
        repository.save(userOne);
        Optional<User> result = repository.findById(userOne.getId());

        assertTrue(result.isPresent());

        repository.deleteById(userOne.getId());
        result = repository.findById(userOne.getId());

        assertFalse(result.isPresent());
    }

    @Test
    void findExistingUserTest() {
        repository.save(userOne);

        Optional<User> result = repository.findById(userOne.getId());

        assertTrue(result.isPresent());
    }

    @Test
    void findNonExistingUserTest() {
        Optional<User> result = repository.findById(userOne.getId());

        assertTrue(result.isEmpty());
    }

    @Test
    void findByEmail() {
        repository.save(userOne);

        Optional<User> result = repository.findByEmail(userOne.getEmail());

        assertTrue(result.isPresent());
    }

    @Test
    void findAllTest() {
        repository.save(userOne);
        repository.save(userTwo);

        List<User> result = repository.findAll();

        assertEquals(2, result.size());
    }
}
