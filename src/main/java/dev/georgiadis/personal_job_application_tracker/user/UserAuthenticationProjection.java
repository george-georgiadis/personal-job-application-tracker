package dev.georgiadis.personal_job_application_tracker.user;

public interface UserAuthenticationProjection {
    String getEmail();

    String getPassword();

    Role getRole();
}
