package dev.georgiadis.personal_job_application_tracker.user.dto;

import dev.georgiadis.personal_job_application_tracker.user.Role;

import java.time.OffsetDateTime;
import java.util.UUID;

public class UserResponse {
    private UUID id;
    private String email;
    private Role role;
    private OffsetDateTime createdAt;

    public UserResponse(UUID id, String email, Role role, OffsetDateTime createdAt) {
        this.id = id;
        this.email = email;
        this.role = role;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}
