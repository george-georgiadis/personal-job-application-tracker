package dev.georgiadis.personal_job_application_tracker.company.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record CompanyCreateRequest(
        @NotBlank(message = "The company name is mandatory.")
        String name,
        @Size(max = 255, message = "The website must not exceed 255 characters.")
        @URL(message = "The field website must be a valid URL.")
        String website,
        String industry,
        @Size(max = 255, message = "The location must not exceed 255 characters.")
        String location
) {
        public CompanyCreateRequest {
                if (name != null) {
                        name = name.trim();
                }
        }
}
