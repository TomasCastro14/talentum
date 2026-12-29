package com.tomascastro.talentum;

import com.tomascastro.talentum.model.*;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    private User newUser(){
        return User.create(
                "John",
                "Doe",
                "johndoe@example.com",
                Role.CANDIDATE
        );
    }

    private User newRecruiter(){
        return User.create(
                "Jane ",
                "Roe",
                "janeroe@example.com",
                Role.RECRUITER
        );
    }

    private Resume newResume(){
        return new Resume(
            Set.of("Java", "Python", "C#"),
            "Technology",
            "Buenos Aires",
            WorkMode.REMOTE
        );
    }

    @Test
    public void isActiveAndDoesntHaveCV() {
        User user = this.newUser();

        assertNull(user.getResume());
        assertEquals(AccountStatus.ACTIVE, user.getStatus());
    }

    @Test
    public void userCanChangeCV() {
        User user = this.newUser();
        Resume resume = this.newResume();

        user.updateResume(resume);
        assertEquals(resume, user.getResume());
    }

    @Test
    public void bloquedUserIsNotActive() {
        User user = this.newUser();

        user.changeStatus(AccountStatus.BLOCKED);

        assertFalse(user.isActive());
    }

    @Test
    public void recruiterCantHaveCV() {
        User recruiter = this.newRecruiter();
        Resume resume = this.newResume();

        assertThrows(IllegalStateException.class,
                () -> recruiter.updateResume(resume)
        );

        assertNull(recruiter.getResume());
    }

    @Test
    public void userMostHaveEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> User.create("Robert", "Roe", " ", Role.CANDIDATE)
        );
    }
}
