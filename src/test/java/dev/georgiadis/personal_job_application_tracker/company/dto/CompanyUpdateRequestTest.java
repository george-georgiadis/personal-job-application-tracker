package dev.georgiadis.personal_job_application_tracker.company.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class CompanyUpdateRequestTest {
    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
        factory.close();
    }

    @Test
    void createUpdateRequest_shouldPassValidation_whenAllFieldsAreValid() {
        CompanyUpdateRequest request = new CompanyUpdateRequest("Example",
                "https://www.example.com", "Fintech", "London");

        Set<ConstraintViolation<CompanyUpdateRequest>> violations = validator.validate(request);

        assertThat(violations).isEmpty();
    }

    @Test
    void createUpdateRequest_shouldReturnViolation_whenNameIsNull() {
        CompanyUpdateRequest request = new CompanyUpdateRequest(null,
                "https://www.example.com", "Fintech", "London");

        Set<ConstraintViolation<CompanyUpdateRequest>> violations = validator.validate(request);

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
    void createUpdateRequest_shouldReturnViolation_whenNameIsBlank() {
        CompanyUpdateRequest request = new CompanyUpdateRequest("",
                "https://www.example.com", "Fintech", "London");

        Set<ConstraintViolation<CompanyUpdateRequest>> violations = validator.validate(request);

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
    void createUpdateRequest_shouldReturnViolation_whenNameIsBlankWithSpace() {
        CompanyUpdateRequest request = new CompanyUpdateRequest(" ",
                "https://www.example.com", "Fintech", "London");

        Set<ConstraintViolation<CompanyUpdateRequest>> violations = validator.validate(request);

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
    void createUpdateRequest_shouldReturnViolation_whenWebsiteExceeds255Characters() {
        CompanyUpdateRequest request = new CompanyUpdateRequest("Example",
                urlWithLength(256), "Fintech", "London");

        Set<ConstraintViolation<CompanyUpdateRequest>> violations = validator.validate(request);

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
    void createUpdateRequest_shouldReturnViolation_whenWebsiteIsNotAValidURL() {
        CompanyUpdateRequest request = new CompanyUpdateRequest("Example",
                "not-a-url", "Fintech", "London");

        Set<ConstraintViolation<CompanyUpdateRequest>> violations = validator.validate(request);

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
    void createUpdateRequest_shouldPassValidation_whenWebsiteIsNull() {
        CompanyUpdateRequest request = new CompanyUpdateRequest("Example",
                null, "Fintech", "London");

        Set<ConstraintViolation<CompanyUpdateRequest>> violations = validator.validate(request);

        assertThat(violations).isEmpty();
    }

    @Test
    void createUpdateRequest_shouldReturnViolation_whenLocationExceeds256Chars() {
        CompanyUpdateRequest request = new CompanyUpdateRequest("Example",
                "https://www.example.com", "Fintech", locationWithLength(256));

        Set<ConstraintViolation<CompanyUpdateRequest>> violations = validator.validate(request);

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
    void createUpdateRequest_shouldPassValidation_whenLocationIsNull() {
        CompanyUpdateRequest request = new CompanyUpdateRequest("Example",
                null, "Fintech", null);

        Set<ConstraintViolation<CompanyUpdateRequest>> violations = validator.validate(request);

        assertThat(violations).isEmpty();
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
