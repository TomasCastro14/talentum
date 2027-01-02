package com.tomascastro.talentum.persistence;

import com.tomascastro.talentum.model.JobPosting;
import com.tomascastro.talentum.model.Role;
import com.tomascastro.talentum.model.User;
import com.tomascastro.talentum.model.WorkMode;
import com.tomascastro.talentum.persistence.json.JsonJobRepository;
import com.tomascastro.talentum.persistence.json.JsonUserRepository;
import com.tomascastro.talentum.repository.JobPostingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class JobPostPersistenceTest {

    @TempDir
    public Path temp;
    private LocalDate today = LocalDate.now();
    private JobPostingRepository repository;
    private JobPosting jobPostingOne;
    private JobPosting jobPostingTwo;
    private JobPosting jobPostingThree;

    @BeforeEach
    void setUp() {
        repository = new JsonJobRepository(
                temp.resolve("jobs.json"),
                new ObjectMapper()
        );

        jobPostingOne = JobPosting.create(
                UUID.randomUUID(),            // recruiterId
                "Acme",                       // company
                "Java Developer",             // title
                "Backend role",               // description
                "Technology",                 // industry
                "Buenos Aires",               // location
                WorkMode.REMOTE,
                Set.of("Java", "Spring"),     // skills
                LocalDate.of(2030, 12, 15)
        );

        jobPostingTwo = JobPosting.create(
                UUID.randomUUID(),
                "Acme",
                "JavaScript Developer",
                "Frontend role",
                "Technology",
                "Buenos AIres",
                WorkMode.REMOTE,
                Set.of("JavaScript", "Spring"),
                LocalDate.of(2030, 12, 15)
        );

        jobPostingThree = JobPosting.create(
                UUID.randomUUID(),
                "Acme",
                "SQL Query Master",
                "Databases",
                "Technology",
                "Buenos Aires",
                WorkMode.HYBRID,
                Set.of("SQL", "Spring"),
                LocalDate.of(2026, 12, 1)
        );
    }

    @Test
    void saveJobTest() {
        repository.save(jobPostingOne);

        Optional<JobPosting> result =
                repository.findById(jobPostingOne.getId());

        assertTrue(result.isPresent());
        assertEquals(jobPostingOne.getTitle(), result.get().getTitle());
    }

    @Test
    void deleteByIdTest() {
        repository.save(jobPostingOne);

        Optional<JobPosting> result =
                repository.findById(jobPostingOne.getId());

        assertTrue(result.isPresent());

        repository.deleteById(jobPostingOne.getId());

        result = repository.findById(jobPostingOne.getId());

        assertFalse(result.isPresent());
    }

    @Test
    void findExistingJobTest() {
        repository.save(jobPostingOne);

        Optional<JobPosting> result =
                repository.findById(jobPostingOne.getId());

        assertTrue(result.isPresent());
    }

    @Test
    void findNonExistingJobTest() {
        Optional<JobPosting> result =
                repository.findById(jobPostingOne.getId());

        assertTrue(result.isEmpty());
    }

    @Test
    void findAllTest() {
        repository.save(jobPostingOne);
        repository.save(jobPostingTwo);

        List<JobPosting> result = repository.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void findOpenJobPostingsTest() {
        repository.save(jobPostingOne);
        repository.save(jobPostingTwo);
        repository.save(jobPostingThree); // <-- This is closed

        List<JobPosting> result = repository.findOpen(today);

        assertEquals(2, result.size());
    }
}
