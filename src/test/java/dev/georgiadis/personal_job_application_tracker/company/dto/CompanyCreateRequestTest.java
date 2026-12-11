package dev.georgiadis.personal_job_application_tracker.company.dto;

import jakarta.validation.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class CompanyCreateRequestTest {
    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
        factory.close();
    }

    @Test
    void createCompanyRequest_shouldPassValidation_whenAllFieldsAreValid() {
        CompanyCreateRequest request = new CompanyCreateRequest("Example", "https://www.example.com", "Fintech", "London");

        Set<ConstraintViolation<CompanyCreateRequest>> violations = validator.validate(request);

        assertThat(violations).isEmpty();
    }

    @Test
    void createCompanyRequest_shouldReturnViolation_whenNameNull() {
        CompanyCreateRequest request = new CompanyCreateRequest(null, "https://www.example.com", "Fintech", "London");

        Set<ConstraintViolation<CompanyCreateRequest>> violations = validator.validate(request);

        assertThat(violations)
                .hasSize(1)
                .singleElement()
                .satisfies(violation -> {
                        assertThat(violation.getPropertyPath().toString()).isEqualTo("name");
                        assertThat(violation.getMessage()).isEqualTo("The company name is mandatory.");
                    }
                );
    }

    @Test
    void createCompanyRequest_shouldReturnViolation_whenNameIsBlank() {
        CompanyCreateRequest request = new CompanyCreateRequest("", "https://www.example.com", "Fintech", "London");

        Set<ConstraintViolation<CompanyCreateRequest>> violations = validator.validate(request);

        assertThat(violations)
                .hasSize(1)
                .singleElement()
                .satisfies(violation -> {
                            assertThat(violation.getPropertyPath().toString()).isEqualTo("name");
                            assertThat(violation.getMessage()).isEqualTo("The company name is mandatory.");
                        }
                );
    }

    @Test
    void createCompanyRequest_shouldReturnViolation_whenNameIsBlankWithSpace() {
        CompanyCreateRequest request = new CompanyCreateRequest(" ", "https://www.example.com", "Fintech", "London");

        Set<ConstraintViolation<CompanyCreateRequest>> violations = validator.validate(request);

        assertThat(violations)
                .hasSize(1)
                .singleElement()
                .satisfies(violation -> {
                            assertThat(violation.getPropertyPath().toString()).isEqualTo("name");
                            assertThat(violation.getMessage()).isEqualTo("The company name is mandatory.");
                        }
                );
    }

    @Test
    void createCompanyRequest_shouldReturnViolation_whenURLExceeds255Chars() {
        CompanyCreateRequest request = new CompanyCreateRequest("Example",
                urlWithLength(256),
                "Fintech",
                "London");

        Set<ConstraintViolation<CompanyCreateRequest>> violations = validator.validate(request);

        assertThat(violations)
                .hasSize(1)
                .singleElement()
                .satisfies(violation -> {
                            assertThat(violation.getPropertyPath().toString()).isEqualTo("website");
                            assertThat(violation.getMessage()).isEqualTo("The website must not exceed 255 characters.");
                        }
                );
    }

    @Test
    void createCompanyRequest_shouldReturnViolation_whenURLIsNotValid() {
        CompanyCreateRequest request = new CompanyCreateRequest("Example",
                "not-a-valid-url",
                "Fintech",
                "London");

        Set<ConstraintViolation<CompanyCreateRequest>> violations = validator.validate(request);

        assertThat(violations)
                .hasSize(1)
                .singleElement()
                .satisfies(violation -> {
                            assertThat(violation.getPropertyPath().toString()).isEqualTo("website");
                            assertThat(violation.getMessage()).isEqualTo("The field website must be a valid URL.");
                        }
                );
    }

    @Test
    void createCompanyRequest_shouldPassValidation_whenURLIsNull() {
        CompanyCreateRequest request = new CompanyCreateRequest("Example",
                null,
                "Fintech",
                "London");

        Set<ConstraintViolation<CompanyCreateRequest>> violations = validator.validate(request);

        assertThat(violations).isEmpty();
    }

    @Test
    void createCompanyRequest_shouldReturnViolation_whenLocationExceeds255Chars() {
        CompanyCreateRequest request = new CompanyCreateRequest("Example",
                "https://www.example.com",
                "Fintech",
                locationWithLength(256)
                );

        Set<ConstraintViolation<CompanyCreateRequest>> violations = validator.validate(request);

        assertThat(violations)
                .hasSize(1)
                .singleElement()
                .satisfies(violation -> {
                            assertThat(violation.getPropertyPath().toString()).isEqualTo("location");
                            assertThat(violation.getMessage()).isEqualTo("The location must not exceed 255 characters.");
                        }
                );
    }

    @Test
    void createCompanyRequest_shouldPassValidation_whenLocationIsNull() {
        CompanyCreateRequest request = new CompanyCreateRequest("Example",
                "https://www.example.com",
                "Fintech",
                null
        );

        Set<ConstraintViolation<CompanyCreateRequest>> violations = validator.validate(request);

        assertThat(violations).hasSize(0);
    }

    //------------------------------------------- HELPER METHODS ---------------------------------------
    private String urlWithLength(int length) {
        String prefix = "https://www.example.com";
        int remaining = Math.max(0, length - prefix.length());
        return prefix + "a".repeat(remaining);
    }

    private String locationWithLength(int length) {
        String prefix = "London";
        int remaining = Math.max(0, length - prefix.length());
        return prefix + "a".repeat(remaining);
    }
}
