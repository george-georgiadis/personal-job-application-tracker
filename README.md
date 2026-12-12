# Personal Job Application Tracker

A full-stack web application designed to help users organize, manage and monitor their job search activities.

The application provides a centralized platform for tracking job opportunities, applications, recruitment stages, interviews, follow-ups and related documents.

This project is also a practical software engineering project focused on Java Backend Development and the Spring ecosystem.

## Technology Stack

### Backend
- Java 25
- Spring Boot 4.2
- Spring Web MVC
- Spring Data JPA
- Hibernate
- Spring Security
- Bean Validation
- Maven

### Database
- PostgreSQL 17
- Docker
- Docker Compose
- Flyway

### Frontend
- React
- JavaScript
- CSS

## Implemented Features

### User Management & Authentication
- User registration.
- User authentication and login.
- Logout functionality.
- Secure password hashing using BCrypt.
- Protected REST endpoints.
- Registration validation.
- Prevention of public assignment of privileged roles.

### Company Management
- Create, retrieve and update companies.
- Company activation and deactivation.
- User-specific company ownership.
- Prevention of duplicate company names for the same user.
- Ownership restrictions on company operations.

## Planned Features

The following functionality is planned as part of the project's development roadmap:

- Job application management.
- Wishlist management.
- Application status tracking and history.
- Interview management.
- Follow-up management.
- Document upload and management.
- Dashboard and application statistics.
- Search, filtering, sorting and pagination.
- Additional automated testing and backend test coverage.
- React frontend integration.

## Project Structure

The project follows a structured backend architecture based on separation of concerns and layered design.

The backend is organized around the main application responsibilities, with dedicated components for controllers, services, repositories, domain entities, DTOs and exception handling.

Additional project documentation and architecture materials are maintained in the repository.

## Getting Started

### Prerequisites

Make sure you have the following installed:

- JDK 25
- Docker Desktop
- Git

### Clone the Repository

```bash
git clone https://github.com/george-georgiadis/personal-job-application-tracker.git
```

Navigate to the project directory:

```bash
cd personal-job-application-tracker
```

### Start PostgreSQL

Start the PostgreSQL database using Docker Compose:

```bash
docker compose up -d
```

### Run the Application

Use the Maven Wrapper to build and run the Spring Boot application:

```bash
./mvnw clean verify
```

```bash
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd` instead of `./mvnw`.

Database configuration must be provided through the project's environment configuration.

## Project Documentation

Detailed project documentation is available in the repository:

- [Product Requirements Document (PRD)](01%20-%20Planning/Product%20Requirements%20Document%20(PRD).md)
- [Development Roadmap](01%20-%20Planning/Development%20Roadmap.md)
- [Architecture Documentation](02%20-%20Architecture/)

## Project Status

**Current Phase:** Phase 4 — Core Backend: Companies & Job Applications

**Development Status:** In Progress

The project is being developed incrementally, following the defined requirements and development roadmap.

The backend is the primary development focus. Frontend development will follow after the core backend functionality is implemented.

## Development Principles

The project follows these principles:

- Incremental feature development.
- Separation of concerns and maintainable architecture.
- Understanding technologies before implementation.
- Automated testing alongside feature development.
- Meaningful Git commits and feature branch workflow.
- Avoiding unnecessary complexity and premature optimization.

---

**Author:** George Georgiadis