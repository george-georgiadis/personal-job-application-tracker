package dev.georgiadis.personal_job_application_tracker.company;

import dev.georgiadis.personal_job_application_tracker.company.dto.CompanyCreateRequest;
import dev.georgiadis.personal_job_application_tracker.company.dto.CompanyResponse;
import dev.georgiadis.personal_job_application_tracker.config.SecurityConfig;
import dev.georgiadis.personal_job_application_tracker.security.CustomUserDetailsService;
import dev.georgiadis.personal_job_application_tracker.user.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Import(SecurityConfig.class)
@WebMvcTest(CompanyController.class)
public class CompanyControllerTest {
    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    private CompanyService companyService;

    @MockitoBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createCompany_shouldReturnCreated_whenRequestIsValid() throws Exception {
        CompanyCreateRequest request = new CompanyCreateRequest(
                "Example",
                "https://www.example.com",
                "Fintech",
                "London"
        );

        UUID id = UUID.randomUUID();
        CompanyResponse response = new CompanyResponse(
                id,
                "Example",
                "https://www.example.com",
                "Fintech",
                "London",
                true,
                OffsetDateTime.now(),
                OffsetDateTime.now()
        );

        when(companyService.createCompany(request)).thenReturn(response);
        mockMvc.perform(post("/api/companies")
                        .with(user("George"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.name").value(response.name()))
                .andExpect(jsonPath("$.website").value(response.website()))
                .andExpect(jsonPath("$.industry").value(response.industry()))
                .andExpect(jsonPath("$.location").value(response.location()))
                .andExpect(jsonPath("$.isActive").value(true))
                .andExpect(jsonPath("$.createdAt").isNotEmpty())
                .andExpect(jsonPath("$.updatedAt").isNotEmpty())
                .andExpect(header().string("Location", "/api/companies/" + id));
    }

    @Test
    void getAllCompanies_shouldReturnCompanies_whenUserIsAuthenticated() throws Exception {
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        CompanyResponse response1 = new CompanyResponse(
                id1,
                "Example",
                "https://www.example.com",
                "Fintech",
                "London",
                true,
                OffsetDateTime.now(),
                OffsetDateTime.now()
        );
        CompanyResponse response2 = new CompanyResponse(
                id2,
                "Another",
                "https://www.another.com",
                "Software",
                "Athens",
                true,
                OffsetDateTime.now(),
                OffsetDateTime.now()
        );

        when(companyService.getAllCompanies()).thenReturn(List.of(response1, response2));

        mockMvc.perform(get("/api/companies")
                .with(user("George")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].name").value("Example"))
                .andExpect(jsonPath("$[0].id").value(id1.toString()))
                .andExpect(jsonPath("$[1].name").value("Another"))
                .andExpect(jsonPath("$[1].id").value(id2.toString()));

        verify(companyService).getAllCompanies();
    }

    @Test
    void getAllCompanies_shouldReturnUnauthorized_whenUserIsNotAuthenticated() throws Exception {
        mockMvc.perform(get("/api/companies"))
                .andExpect(status().isUnauthorized());

        verify(companyService, never()).getAllCompanies();
    }
}
