package dev.georgiadis.personal_job_application_tracker.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmailIgnoreCase(String email);

    Optional<UserAuthenticationProjection> findUserDetailsByEmailIgnoreCase(String email);
}
