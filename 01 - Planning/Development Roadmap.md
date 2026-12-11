# Development Roadmap

**Version:** 1.0  
**Source of Truth:** This document tracks the official development tasks and progress of the project.

---

# Phase 0 — Project Initialization

- [x] Create GitHub repository
- [x] Initialize local Git repository and connect GitHub remote
- [x] Verify local repository and Git history
- [ ] Create initial README.md
- [x] Generate Spring Boot project using Spring Initializr
- [x] Configure Maven and project dependencies
- [x] Configure PostgreSQL using Docker Compose
- [x] Create `.env` configuration
- [x] Configure database connection
- [x] Configure Git ignore rules
- [x] Verify Spring Boot application startup
- [x] Run Maven `clean verify` successfully
- [x] Create initial Git commit


---

# Phase 1 — Project Documentation

- [x] Define project objectives and scope 
- [x] Define functional requirements
- [x] Define non-functional requirements
- [x] Define initial technology stack 
- [x] Define MVP scope
- [x] Create PRD v1.0
- [x] Create Development Roadmap
- [ ] Review and finalize project documentation
- [ ] Commit project documentation and Obsidian configuration changes

**Deliverables:**

- [x] Product Requirements Document (PRD).md
- [x] Development Roadmap.md

---

# Phase 2 — Architecture & Database Design

## 2.1 Application Architecture

- [ ] Understand layered architecture
- [ ] Define Controller, Service and Repository responsibilities
- [ ] Define package structure
- [ ] Define DTO strategy
- [ ] Define entity relationships
- [ ] Define exception handling strategy

## 2.2 Database Design

- [x] Design User entity
- [x] Design Company entity
- [x] Design JobApplication entity
- [x] Design ApplicationStatusHistory entity
- [x] Design Interview entity
- [x] Design FollowUp entity
- [x] Design Document entity
- [x] Design Document-Application association
- [x] Define relationships and cardinality
- [x] Define database constraints
- [x] Review initial ER diagram

## 2.3 Database Implementation Preparation

- [x] Understand JPA entity mapping
- [x] Understand Hibernate
- [x] Understand entity lifecycle
- [x] Understand cascade operations
- [x] Understand database migrations
- [x] Select and configure a database migration strategy

**Deliverables:**

- [x] Architecture documentation
- [x] ER diagram
- [x] Initial database design

---

# Phase 3 — Spring Security & User Management

## 3.1 Security Fundamentals

- [x] Understand authentication vs authorization
- [x] Understand Spring Security architecture
- [x] Understand SecurityFilterChain
- [x] Understand password hashing
- [x] Understand BCrypt
- [x] Understand security filters and request processing
- [x] Evaluate session-based vs token-based authentication

## 3.2 User Management

- [x] Implement User entity
- [x] Implement User Repository
- [x] Define user roles
- [x] Implement registration DTOs
- [x] Implement registration validation
- [x] Implement user registration service
- [x] Implement password hashing
- [x] Implement registration endpoint
- [x] Prevent public assignment of privileged roles

## 3.3 Authentication

- [x] Configure Spring Security
- [x] Implement login
- [x] Implement logout
- [x] Configure authentication mechanism
- [x] Implement authentication failure handling
- [x] Secure protected endpoints

## 3.4 Authorization

- [ ] Implement user-specific data ownership
- [ ] Prevent unauthorized access to other users' records
- [ ] Configure authorization rules
- [ ] Implement appropriate access-denied handling

## 3.5 Security Testing

- [x] Test registration
- [x] Test duplicate email handling
- [x] Test password hashing
- [x] Test login success and failure
- [x] Test protected endpoints
- [ ] Test authorization boundaries

**Deliverable:** Functional user registration and authentication system.

---

# Phase 4 — Core Backend: Companies & Job Applications

## 4.1 Company Management

### Domain Model

- [x] Implement Company entity
- [x] Associate each Company with its owning User
- [x] Implement Company Repository
- [x] Define Company DTOs

### Business Logic

- [x] Implement company creation
- [x] Implement company retrieval scoped to the authenticated user
- [x] Implement company update
- [x] Implement company activation and deactivation
- [x] Validate company data
- [x] Prevent duplicate company names for the same user, ignoring case
- [ ] Prevent selecting inactive companies for new applications
- [ ] Preserve existing application associations when a company is deactivated
- [ ] Prevent permanent deletion while the company is associated with applications

### REST API

- [x] Implement Company Controller and REST endpoints
- [x] Apply authenticated-user ownership restrictions

### Testing

- [x] Test company CRUD and activation/deactivation
- [x] Test duplicate-name handling
- [x] Test user ownership boundaries
- [ ] Test deletion restrictions for companies linked to applications
- [ ] Test inactive-company restrictions when creating applications
- [ ] Test preservation of existing application associations after company deactivation

## 4.2 JobApplication Domain Model

- [ ] Implement JobApplication entity
- [ ] Implement application status representation
- [ ] Associate applications with their owning users
- [ ] Associate applications with a Company owned by the same user
- [ ] Implement JPA Repository
- [ ] Define application DTOs

## 4.3 JobApplication Business Logic

- [ ] Implement application creation
- [ ] Implement application retrieval
- [ ] Implement application update
- [ ] Implement application deletion
- [ ] Implement application validation
- [ ] Implement Wishlist management
- [ ] Implement Wishlist-to-Applied transition
- [ ] Validate Application Date when transitioning to APPLIED
- [ ] Implement application status updates
- [ ] Enforce user ownership and same-owner Company association

## 4.4 Status History

- [ ] Implement ApplicationStatusHistory entity
- [ ] Automatically record status changes
- [ ] Record previous and new status
- [ ] Record date and time
- [ ] Implement status history retrieval

## 4.5 REST API

- [ ] Implement Job Application Controller
- [ ] Define REST endpoints
- [ ] Implement appropriate HTTP status codes

## 4.6 Testing

- [ ] Test application CRUD operations
- [ ] Test application validation
- [ ] Test Wishlist management and Wishlist-to-Applied transition
- [ ] Test application status updates and status history
- [ ] Test user ownership and Company ownership boundaries
- [ ] Test application deletion and dependent-record handling

**Deliverable:** Functional Company and Job Application REST APIs.

---

# Phase 5 — Interviews & Follow-ups

## 5.1 Interview Management

- [ ] Implement Interview entity
- [ ] Associate interviews with applications
- [ ] Implement Interview Repository
- [ ] Implement Interview Service
- [ ] Implement interview creation
- [ ] Implement interview retrieval
- [ ] Implement interview updates
- [ ] Implement interview deletion
- [ ] Implement interview validation
- [ ] Implement Interview Controller and REST endpoints

## 5.2 Follow-up Management

- [ ] Implement FollowUp entity
- [ ] Associate follow-ups with applications
- [ ] Implement FollowUp Repository
- [ ] Implement FollowUp Service
- [ ] Implement follow-up creation
- [ ] Implement follow-up retrieval
- [ ] Implement follow-up updates
- [ ] Implement follow-up completion
- [ ] Support feedback requests for rejected applications
- [ ] Implement Follow-up Controller and REST endpoints

## 5.3 Testing

- [ ] Test interview operations
- [ ] Test interview validation
- [ ] Test follow-up operations
- [ ] Test follow-up completion and feedback recording
- [ ] Test application associations
- [ ] Test user ownership restrictions

**Deliverable:** Complete interview and follow-up management.

---

# Phase 6 — Document Management

## 6.1 Java File Handling

- [ ] Understand Java File I/O
- [ ] Understand `java.nio.file`
- [ ] Understand file paths and directories
- [ ] Understand file storage and retrieval
- [ ] Understand Spring MultipartFile
- [ ] Understand file validation and security

## 6.2 Document Backend

- [ ] Implement Document entity
- [ ] Implement document-application association
- [ ] Define document metadata
- [ ] Configure document storage location
- [ ] Implement file upload
- [ ] Implement file retrieval
- [ ] Implement file download
- [ ] Implement document association with multiple applications
- [ ] Implement document version management
- [ ] Validate file types
- [ ] Validate file sizes
- [ ] Protect documents from unauthorized access
- [ ] Implement document REST endpoints

## 6.3 File Lifecycle

- [ ] Implement safe document deletion
- [ ] Prevent deletion of shared documents
- [ ] Handle orphaned document files

## 6.4 Testing

- [ ] Test document upload, retrieval and download
- [ ] Test file type and size validation
- [ ] Test document version management
- [ ] Test document association with multiple applications
- [ ] Test safe deletion of document associations
- [ ] Test that shared physical files are not deleted while still referenced
- [ ] Test unauthorized document access

**Deliverable:** Functional document storage and management system.

---

# Phase 7 — Search, Filtering & Pagination

- [ ] Understand Spring Data JPA query methods
- [ ] Understand JPQL
- [ ] Understand Specifications and dynamic queries
- [ ] Implement company search
- [ ] Implement job title search
- [ ] Implement status filtering
- [ ] Implement date range filtering
- [ ] Support combined filters
- [ ] Implement sorting
- [ ] Implement pagination
- [ ] Verify user-specific query restrictions

## 7.1 Testing

- [ ] Test company and job title search
- [ ] Test status and date range filtering
- [ ] Test combined filters
- [ ] Test sorting
- [ ] Test pagination
- [ ] Verify search results are restricted to the authenticated user

**Deliverable:** Searchable and filterable application database.

---

# Phase 8 — Dashboard Backend

## 8.1 Dashboard Functionality

- [ ] Define dashboard data requirements
- [ ] Implement application statistics
- [ ] Implement applications grouped by status
- [ ] Implement upcoming interviews retrieval
- [ ] Implement pending follow-ups retrieval
- [ ] Implement approaching deadlines retrieval
- [ ] Implement dashboard REST endpoints

## 8.2 Testing

- [ ] Test application statistics and status grouping
- [ ] Test upcoming interviews retrieval
- [ ] Test pending follow-ups retrieval
- [ ] Test approaching deadlines retrieval
- [ ] Verify calculations and user-specific results

## 8.3 Backend Review & Documentation

- [ ] Review package structure
- [ ] Review separation of concerns
- [ ] Review exception handling
- [ ] Review database queries
- [ ] Review security configuration
- [ ] Review technical debt
- [ ] Update API documentation
- [ ] Prepare backend README

**Deliverable:** Tested and documented backend, including the Dashboard REST API.

---

# Phase 9 — Frontend Development

## 9.1 Frontend Setup

- [ ] Create React application
- [ ] Configure project structure
- [ ] Configure API communication
- [ ] Select a simple dashboard UI template
- [ ] Configure frontend environment variables

## 9.2 Authentication UI

- [ ] Implement registration page
- [ ] Implement login page
- [ ] Implement logout functionality
- [ ] Handle authentication state
- [ ] Handle unauthorized responses

## 9.3 Application Management UI

- [ ] Implement application dashboard
- [ ] Implement application listing
- [ ] Implement application creation form
- [ ] Implement application editing
- [ ] Implement application details
- [ ] Implement status updates
- [ ] Implement Wishlist view
- [ ] Implement search and filtering

## 9.4 Additional Features

- [ ] Implement interview management UI
- [ ] Implement follow-up management UI
- [ ] Implement document management UI
- [ ] Implement status history view
- [ ] Implement dashboard statistics
- [ ] Implement upcoming activity sections

**Deliverable:** Functional React frontend.

---

# Phase 10 — Integration & Finalization

## 10.1 Integration

- [ ] Connect frontend with backend
- [ ] Verify authentication workflow
- [ ] Verify complete job application workflow
- [ ] Verify interview and follow-up workflows
- [ ] Verify document upload and retrieval
- [ ] Verify dashboard data
- [ ] Test complete user experience

## 10.2 Final Review

- [ ] Fix identified bugs
- [ ] Review security and validation
- [ ] Review application performance
- [ ] Update README
- [ ] Document installation and execution
- [ ] Prepare GitHub repository
- [ ] Prepare portfolio project showcase

**Deliverable:** Complete Personal Job Application Tracker.

---

# Phase 11 — Homelab Deployment (Future)

- [ ] Prepare production configuration
- [ ] Containerize Spring Boot backend
- [ ] Configure Docker Compose for full application
- [ ] Configure persistent storage
- [ ] Configure production environment variables
- [ ] Review authentication and security settings
- [ ] Deploy to homelab
- [ ] Configure reverse proxy and HTTPS
- [ ] Test remote access

**Deliverable:** Self-hosted application.

---

# Development Rules

1. Work milestone by milestone and task by task.
2. Do not skip tasks without understanding and completing them.
3. Learn unfamiliar concepts before implementing them.
4. The developer writes the implementation; the mentor explains, guides and reviews.
5. Implement automated tests alongside each feature.
6. Use Git commits at meaningful checkpoints.
7. Update this roadmap whenever a task is completed.
8. Do not mark tasks complete before implementation and review.
9. Keep the PRD and this Roadmap as the project's source of truth.
10. Avoid unnecessary complexity and premature optimization.

---

# Development Context

**Next Task:** Prevent selecting inactive companies for new applications.

**Last Completed Git Commit:** `e4aa79a` (Phase 3 merged into `main`).

**Next Git Checkpoint:** Complete the agreed Phase 4 implementation checkpoint before committing.
