package com.tomascastro.talentum.model;

import java.util.Objects;
import java.util.UUID;

public class User {
    private final UUID id;
    private final String firstName;
    private final String lastName;
    private String email;
    private Role role;
    private AccountStatus status;
    private Resume resume;

    public User(UUID id, String firstName, String lastName, String email, Role role, AccountStatus status) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.firstName = firstName;
        this.lastName = lastName;
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email is required");
        }
        this.email = email;
        this.role = role;
        this.status = status;
    }

    public static User create(String firstName, String lastName, String email, Role role){
        return new User(UUID.randomUUID(), firstName, lastName, email, role, AccountStatus.ACTIVE);
    }

    public boolean isCandidate(){
        return role == Role.CANDIDATE;
    }

    public boolean isActive(){
        return status == AccountStatus.ACTIVE;
    }

    public void updateResume(Resume resume){
        this.resume = resume;
    }

    public void changeStatus(AccountStatus status){
        this.status = status;
    }
}
