package com.tomascastro.talentum.persistence;

import com.tomascastro.talentum.model.*;
import com.tomascastro.talentum.persistence.json.JsonJobApplicationRepository;
import com.tomascastro.talentum.persistence.json.JsonJobRepository;
import com.tomascastro.talentum.repository.JobApplicationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class JobApplicationPersistenceTest {
    @TempDir
    public Path temp;
    private JobApplicationRepository repository;
    private JobApplication jobApplicationOne;
    private JobApplication jobApplicationTwo;
    private JobApplication jobApplicationThree;
    private User userOne;
    private User userTwo;
    private JobPosting jobPostingOne;
    private JobPosting jobPostingTwo;

    @BeforeEach
    void setUp() {
        repository = new JsonJobApplicationRepository(
                temp.resolve("applications.json"),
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

        jobApplicationOne = JobApplication.create(
                userOne.getId(),
                jobPostingOne.getId(),
                10,
                ApplicationSource.MANUAL,
                Instant.now()
        );

        jobApplicationTwo = JobApplication.create(
                userTwo.getId(),
                jobPostingOne.getId(),
                10,
                ApplicationSource.AUTOMATIC,
                Instant.now()
        );

        jobApplicationThree = JobApplication.create(
                userOne.getId(),
                jobPostingTwo.getId(),
                10,
                ApplicationSource.MANUAL,
                Instant.now()
        );
    }

    @Test
    void findByCandidateTest() {
        repository.save(jobApplicationOne);
        repository.save(jobApplicationTwo);
        repository.save(jobApplicationThree);

        List<JobApplication> result = repository.findByCandidate(userOne.getId());

        assertEquals(2, result.size());
    }

    @Test
    void findByJobPostingTest() {
        repository.save(jobApplicationOne);
        repository.save(jobApplicationTwo);
        repository.save(jobApplicationThree);

        List<JobApplication> result = repository.findByJobPosting(jobPostingOne.getId());

        assertEquals(2, result.size());
    }

    @Test
    void applicationExistsTest() {
        repository.save(jobApplicationOne);

        assertTrue(repository.exists(userOne.getId(),  jobPostingOne.getId()));
    }

    @Test
    void applicationDoesntExistsTest() {
        repository.save(jobApplicationTwo);

        assertFalse(repository.exists(userTwo.getId(), jobPostingTwo.getId()));
    }
}
