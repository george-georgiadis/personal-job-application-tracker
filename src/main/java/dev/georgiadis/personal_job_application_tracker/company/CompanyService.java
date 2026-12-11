package dev.georgiadis.personal_job_application_tracker.company;

import dev.georgiadis.personal_job_application_tracker.company.dto.CompanyCreateRequest;
import dev.georgiadis.personal_job_application_tracker.company.dto.CompanyResponse;
import dev.georgiadis.personal_job_application_tracker.company.dto.CompanyUpdateRequest;
import dev.georgiadis.personal_job_application_tracker.security.CustomUserDetails;
import dev.georgiadis.personal_job_application_tracker.user.User;
import dev.georgiadis.personal_job_application_tracker.user.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class CompanyService {
    private final CompanyRepository repository;
    private final UserRepository userRepository;

    public CompanyService(CompanyRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    public CompanyResponse createCompany(CompanyCreateRequest request) {
        User user = retrieveAuthenticatedUser();

        // Company creation
        Company newCompany = new Company(user,
                request.name(),
                request.website(),
                request.industry(),
                request.location()
        );

        if (repository.existsByNameIgnoreCaseAndUser(newCompany.getName(), user)) {
            throw new DuplicateCompanyException("This company already exists.");
        }

        // Save Company
        Company savedCompany = repository.save(newCompany);

        // Return CompanyResponse
        return CompanyResponse.from(savedCompany);
    }

    @Transactional(readOnly = true)
    public List<CompanyResponse> getAllCompanies() {
        User user = retrieveAuthenticatedUser();
        // Retrieving user's companies
        List<Company> companies =  repository.findAllByUser(user);

        return companies.stream()
                .map(CompanyResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public CompanyResponse getCompanyById(UUID id) {
        User user = retrieveAuthenticatedUser();

        Company company = repository.findCompanyByIdAndUser(id, user)
                .orElseThrow( () -> new CompanyNotFoundException("The requested company was not found."));

        return CompanyResponse.from(company);
    }

    public CompanyResponse updateCompany(UUID id, CompanyUpdateRequest request) {
        User user = retrieveAuthenticatedUser();
        Company company = repository.findCompanyByIdAndUser(id, user)
                .orElseThrow(() -> new CompanyNotFoundException("The requested company was not found."));

        if (repository.existsByNameIgnoreCaseAndUserAndIdNot(request.name(), user, company.getId())) {
            throw new DuplicateCompanyException("This company already exists.");
        }

        company.setName(request.name());
        company.setWebsite(request.website());
        company.setIndustry(request.industry());
        company.setLocation(request.location());

        return CompanyResponse.from(company);
    }

    public CompanyResponse activateCompany(UUID id) {
        User user = retrieveAuthenticatedUser();

        Company company = repository.findCompanyByIdAndUser(id, user)
                .orElseThrow(() -> new CompanyNotFoundException("The requested company was not found."));

        company.activate();

        return CompanyResponse.from(company);
    }

    public CompanyResponse deactivateCompany(UUID id) {
        User user = retrieveAuthenticatedUser();

        Company company = repository.findCompanyByIdAndUser(id, user)
                .orElseThrow(() -> new CompanyNotFoundException("The requested company was not found."));

        company.deactivate();

        return CompanyResponse.from(company);
    }

    // -------------------------------------------- HELPER METHODS ------------------------------------------
    // Retrieve authenticated user
    private User retrieveAuthenticatedUser() {
        String email;

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            throw new AuthenticationCredentialsNotFoundException("Credentials not found.");
        }

        if (auth.getPrincipal() instanceof CustomUserDetails principal) {
            email = principal.getUsername();
        } else {
            throw new AuthenticationCredentialsNotFoundException("Credentials not found.");
        }

        return userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
