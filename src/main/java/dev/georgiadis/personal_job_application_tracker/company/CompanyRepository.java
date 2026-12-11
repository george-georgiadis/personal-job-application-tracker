package dev.georgiadis.personal_job_application_tracker.company;

import dev.georgiadis.personal_job_application_tracker.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CompanyRepository extends JpaRepository<Company, UUID> {
    Optional<Company> findCompanyByNameIgnoreCaseAndUser(String name, User user);

    boolean existsByNameIgnoreCaseAndUser(String name, User user);

    List<Company> findAllByUser(User user);

    Optional<Company> findCompanyByIdAndUser(UUID id, User user);

    boolean existsByNameIgnoreCaseAndUserAndIdNot(String name, User user, UUID id);
}
