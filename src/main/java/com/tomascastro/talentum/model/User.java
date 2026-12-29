package com.tomascastro.talentum.model;

import java.util.Objects;
import java.util.UUID;

public class User implements Identifiable {
    private final UUID id;
    private final String firstName;
    private final String lastName;
    private String email;
    private Role role;
    private AccountStatus status;
    private Resume resume;

    public User(UUID id, String firstName, String lastName, String email, Role role, AccountStatus status, Resume resume) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.firstName = firstName;
        this.lastName = lastName;
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email is required");
        }
        this.email = email;
        this.role = Objects.requireNonNull(role, "role is required");
        this.status = Objects.requireNonNull(status, "status is required");
        this.resume = resume;
    }

    public static User create(String firstName, String lastName, String email, Role role){
        return new User(UUID.randomUUID(), firstName, lastName, email, role, AccountStatus.ACTIVE, null);
    }

    public boolean isCandidate(){
        return role == Role.CANDIDATE;
    }

    public boolean isActive(){
        return status == AccountStatus.ACTIVE;
    }

    public void updateResume(Resume resume){
        if(this.role != Role.CANDIDATE) throw new IllegalStateException("[!] Cannot update resume for -> " + id.toString());
        this.resume = resume;
    }

    public void changeStatus(AccountStatus status){
        this.status = Objects.requireNonNull(status, "status is required");;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public Resume getResume() {
        return resume;
    }
}
