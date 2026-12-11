package dev.georgiadis.personal_job_application_tracker.company;

import dev.georgiadis.personal_job_application_tracker.company.dto.CompanyCreateRequest;
import dev.georgiadis.personal_job_application_tracker.company.dto.CompanyResponse;
import dev.georgiadis.personal_job_application_tracker.company.dto.CompanyUpdateRequest;
import dev.georgiadis.personal_job_application_tracker.security.CustomUserDetails;
import dev.georgiadis.personal_job_application_tracker.user.Role;
import dev.georgiadis.personal_job_application_tracker.user.User;
import dev.georgiadis.personal_job_application_tracker.user.UserAuthenticationProjection;
import dev.georgiadis.personal_job_application_tracker.user.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CompanyServiceTest {
    @Mock
    CompanyRepository companyRepository;

    @Mock
    UserRepository userRepository;

    @Mock
    UserAuthenticationProjection projection;

    @InjectMocks
    CompanyService companyService;

    @Mock
    User user;

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void createCompany_shouldReturnCompanyResponse_whenRequestIsValid() {
        stubAuthenticatedUser();

        CompanyCreateRequest request = new CompanyCreateRequest("Example", null, null, null);
        when(companyRepository.existsByNameIgnoreCaseAndUser(request.name(), user)).thenReturn(false);
        when(companyRepository.save(any(Company.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        CompanyResponse response = companyService.createCompany(request);

        ArgumentCaptor<Company> captor = ArgumentCaptor.forClass(Company.class);
        verify(companyRepository).save(captor.capture());
        Company savedCompany = captor.getValue();

        // Assert
        assertAll (
                () -> assertNotNull(response),
                () -> assertEquals("Example", response.name()),
                () -> assertTrue(response.isActive()),
                () -> assertSame(user, savedCompany.getUser())
        );
    }

    @Test
    void createCompany_shouldThrowDuplicateCompanyException_whenCompanyAlreadyExists() {
        stubAuthenticatedUser();

        CompanyCreateRequest request = new CompanyCreateRequest("Example", null, null, null);
        when(companyRepository.existsByNameIgnoreCaseAndUser(request.name(), user)).thenReturn(true);

        // Assert
        assertThrows(DuplicateCompanyException.class, () -> companyService.createCompany(request));
    }

    @Test
    void createCompany_shouldThrowAuthenticationCredentialsNotFoundException_whenUserIsNotAuthenticated() {
        CompanyCreateRequest request = new CompanyCreateRequest("Example", null, null, null);

        // Assert
        assertThrows(AuthenticationCredentialsNotFoundException.class, () -> companyService.createCompany(request));
    }

    @Test
    void getAllCompanies_shouldReturnCompanyResponses_whenUserIsAuthenticated() {
        stubAuthenticatedUser();

        Company company1 = new Company(user, "Example", null, null, null);
        Company company2 = new Company(user, "AnotherCompany", "www.anothercompany.com", "fintech", "London");
        when(companyRepository.findAllByUser(user)).thenReturn(List.of(
                company1, company2
        ));

        // Act
        List<CompanyResponse> result = companyService.getAllCompanies();
        verify(companyRepository).findAllByUser(user);

        // Assert
        assertThat(result)
                .hasSize(2)
                .extracting(CompanyResponse::name, CompanyResponse::website, CompanyResponse::industry, CompanyResponse::location)
                .containsExactly(
                        tuple("Example", null, null, null),
                        tuple("AnotherCompany", "www.anothercompany.com", "fintech", "London")
                );
    }

    @Test
    void getAllCompanies_shouldReturnBlankList_whenUserIsAuthenticated() {
        // Arrange
        stubAuthenticatedUser();

        when(companyRepository.findAllByUser(user)).thenReturn(Collections.emptyList());

        // Act
        List<CompanyResponse> result = companyService.getAllCompanies();
        verify(companyRepository).findAllByUser(user);

        // Assert
        assertThat(result).isEmpty();
    }

    @Test
    void getAllCompanies_shouldThrowAuthenticationCredentialsNotFoundException_whenUserIsNotAuthenticated() {
        // Assert
        assertThrows(AuthenticationCredentialsNotFoundException.class, () -> companyService.getAllCompanies());
    }

    @Test
    void getCompanyById_shouldReturnCompanyResponse_whenCompanyBelongsToAuthenticatedUser() {
        stubAuthenticatedUser();

        Company company = new Company(user, "Example", null, null, null);
        UUID id = company.getId();
        when(companyRepository.findCompanyByIdAndUser(id, user)).thenReturn(Optional.of(company));

        CompanyResponse response = companyService.getCompanyById(id);
        verify(companyRepository).findCompanyByIdAndUser(id, user);

        assertAll(
                () -> assertEquals("Example", response.name()),
                () -> assertEquals(id, response.id()));
    }

    @Test
    void getCompanyById_shouldThrowCompanyNotFoundException_whenCompanyDoesNotBelongToUser() {
        stubAuthenticatedUser();

        UUID id = UUID.randomUUID();
        when(companyRepository.findCompanyByIdAndUser(id, user)).thenReturn(Optional.empty());

        assertThrows(CompanyNotFoundException.class, () -> companyService.getCompanyById(id));
        verify(companyRepository).findCompanyByIdAndUser(id, user);
    }

    @Test
    void updateCompany_shouldReturnUpdatedCompanyResponse_whenCompanyBelongsToAuthenticatedUser() {
        stubAuthenticatedUser();

        Company company = new Company(user, "Example", null, null, null);
        UUID id = company.getId();
        CompanyUpdateRequest request = new CompanyUpdateRequest("Example Ltd", "example.com", "Fintech", "London");

        when(companyRepository.findCompanyByIdAndUser(id, user)).thenReturn(Optional.of(company));
        when(companyRepository.existsByNameIgnoreCaseAndUserAndIdNot("Example Ltd", user, id)).thenReturn(false);

        CompanyResponse response = companyService.updateCompany(id, request);

        assertAll (
                () -> assertEquals(company.getId(), response.id()),
                () -> assertEquals("Example Ltd", response.name()),
                () -> assertEquals("example.com", response.website()),
                () -> assertEquals("Fintech", response.industry()),
                () -> assertEquals("London", response.location())
        );
        verify(companyRepository).findCompanyByIdAndUser(id, user);
        verify(companyRepository).existsByNameIgnoreCaseAndUserAndIdNot("Example Ltd", user, id);
    }

    @Test
    void updateCompany_shouldThrowDuplicateCompanyException_whenNameAlreadyExists() {
        stubAuthenticatedUser();

        Company company = new Company(user, "Example", null, null, null);
        UUID id = company.getId();
        CompanyUpdateRequest request = new CompanyUpdateRequest("Example Ltd", "example.com", "Fintech", "London");

        when(companyRepository.findCompanyByIdAndUser(id, user)).thenReturn(Optional.of(company));
        when(companyRepository.existsByNameIgnoreCaseAndUserAndIdNot("Example Ltd", user, id)).thenReturn(true);

        assertThrows(DuplicateCompanyException.class, () -> companyService.updateCompany(id, request));
        assertAll(
                () -> assertEquals("Example", company.getName()),
                () -> assertNull(company.getWebsite()),
                () -> assertNull(company.getIndustry()),
                () -> assertNull(company.getLocation())
        );
        verify(companyRepository).findCompanyByIdAndUser(id, user);
        verify(companyRepository).existsByNameIgnoreCaseAndUserAndIdNot("Example Ltd", user, id);
        verifyNoMoreInteractions(companyRepository);
    }

    @Test
    void updateCompany_shouldThrowCompanyNotFoundException_whenCompanyDoesNotBelongToUser() {
        stubAuthenticatedUser();

        UUID id = UUID.randomUUID();
        CompanyUpdateRequest request = new CompanyUpdateRequest("Example Ltd", "example.com", "Fintech", "London");
        when(companyRepository.findCompanyByIdAndUser(id, user)).thenReturn(Optional.empty());

        assertThrows(CompanyNotFoundException.class, () -> companyService.updateCompany(id, request));
        verify(companyRepository).findCompanyByIdAndUser(id, user);
    }

    @Test
    void activateCompany_shouldReturnActiveCompanyResponse_whenCompanyBelongsToAuthenticatedUser() {
        stubAuthenticatedUser();

        Company company = new Company(user, "Example", null, null, null);
        company.deactivate();
        when(companyRepository.findCompanyByIdAndUser(company.getId(), user)).thenReturn(Optional.of(company));

        companyService.activateCompany(company.getId());

        assertTrue(company.isActive());
        verify(companyRepository).findCompanyByIdAndUser(company.getId(), user);
    }

    @Test
    void activateCompany_shouldThrowCompanyNotFoundException_whenCompanyDoesNotBelongToUser() {
        stubAuthenticatedUser();

        Company company = new Company(user, "Example", null, null, null);
        when(companyRepository.findCompanyByIdAndUser(company.getId(), user)).thenReturn(Optional.empty());

        assertThrows(CompanyNotFoundException.class, () -> companyService.activateCompany(company.getId()));
        verify(companyRepository).findCompanyByIdAndUser(company.getId(), user);
    }

    @Test
    void deactivateCompany_shouldReturnInactiveCompanyResponse_whenCompanyBelongsToAuthenticatedUser() {
        stubAuthenticatedUser();

        Company company = new Company(user, "Example", null, null, null);
        when(companyRepository.findCompanyByIdAndUser(company.getId(), user)).thenReturn(Optional.of(company));

        companyService.deactivateCompany(company.getId());

        assertFalse(company.isActive());
        verify(companyRepository).findCompanyByIdAndUser(company.getId(), user);
    }

    @Test
    void deactivateCompany_shouldThrowCompanyNotFoundException_whenCompanyDoesNotBelongToUser() {
        stubAuthenticatedUser();

        Company company = new Company(user, "Example", null, null, null);
        when(companyRepository.findCompanyByIdAndUser(company.getId(), user)).thenReturn(Optional.empty());

        assertThrows(CompanyNotFoundException.class, () -> companyService.deactivateCompany(company.getId()));
        verify(companyRepository).findCompanyByIdAndUser(company.getId(), user);
    }

    //----------------------------------------------- HELPER METHODS ------------------------------------------
    private CustomUserDetails authenticateUser() {
        // Stub the projection
        when(projection.getEmail()).thenReturn("johndoe@example.com");
        when(projection.getRole()).thenReturn(Role.USER);
        CustomUserDetails details = new CustomUserDetails(projection);

        // Get the user authenticated
        Authentication auth = new UsernamePasswordAuthenticationToken(
                details,
                null,
                details.getAuthorities()
        );
        SecurityContextHolder.getContext().setAuthentication(auth);
        return details;
    }

    private void stubAuthenticatedUser() {
        String email = authenticateUser().getUsername();
        when(userRepository.findByEmailIgnoreCase(email)).thenReturn(Optional.of(user));
    }
}