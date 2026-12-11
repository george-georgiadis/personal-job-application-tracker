package dev.georgiadis.personal_job_application_tracker.company;

public class DuplicateCompanyException extends RuntimeException {
    public DuplicateCompanyException(String message) {
        super(message);
    }
}
