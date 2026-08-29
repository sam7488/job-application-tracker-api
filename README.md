# Job Application Tracker

A backend REST API for managing and tracking job applications. This project was built to practice developing a complete Spring Boot application with authentication, authorization, CRUD operations, dynamic querying, statistics, and automated testing.

## Features

* **CRUD operations** for:

  * Job Applications
  * Jobs
  * Companies
  * User management (admin)

* **Authentication & Security**

  * User registration and login
  * JWT-based authentication
  * Role-based authorization
  * User-specific access to job applications
  * Admin-only access to user and role management

* **Layered architecture**

  * Controllers for handling HTTP requests
  * Services for business logic
  * Repositories for database access
  * DTOs and mappers for request/response handling
  * Global exception handling

* **Job application filtering**

  * Application status
  * Company name
  * Job title
  * Location
  * Employment type
  * Work mode
  * Application date range
  * Salary range

* **Dynamic querying**

  * Uses **Spring Data JPA Specifications**
  * Optional filters can be combined dynamically
  * Supports filtering across related entities such as `Job` and `Company`
  * Avoids maintaining separate repository queries for different filter combinations

* **Sorting & Pagination**

  * Supports Spring Data `Pageable`
  * Sorting by fields such as salary, application date, and job title
  * Multiple sorting criteria can be combined

  Example:

  ```text
  ?page=0&size=10&sort=salary,desc&sort=applicationDate,asc
  ```

* **Application Statistics**

  * Total number of applications
  * Application count by status
  * Application count by company
  * Application count by work mode
  * Application count by employment type
  * Average salary of applied jobs
  * Success rate

Statistics are implemented using JPQL aggregation queries with joins, grouping, counting, and aggregation functions.

### Testing

The project includes tests across the main application layers.

#### Repository Integration Tests

* Uses @DataJpaTest
* Tests JPQL queries against an H2 test database
* Verifies aggregation queries and their actual database results
* Tests application statistics such as counts by status, company, work mode, and employment type
* Tests filtering and specification-based queries
* Verifies pagination and query behavior

#### Service Unit Tests

* Uses JUnit 5 and Mockito
* Tests business logic independently from the database
* Mocks repository and dependent services
* Covers successful operations and expected failure scenarios
* Tests user-specific application access and business rules

#### Controller Tests

* Uses MockMvc to test REST endpoints
* Verifies HTTP status codes and JSON response bodies
* Tests request validation and invalid input handling
* Verifies that the correct service methods are called
* Tests path variables, request parameters, request bodies, pagination, and filtering
* Tests successful and failure scenarios at the HTTP layer
* Uses Spring Security test support to verify access to protected endpoints

The tests are separated by responsibility:

```text
Controller Tests
       ↓
HTTP requests, validation, responses, security
       ↓
Service Tests
       ↓
Business logic
       ↓
Repository Integration Tests
       ↓
JPQL, Specifications, database behavior
```

## Current Status

The project is complete with:

* CRUD operations
* JWT authentication
* Role-based authorization
* Request validation
* Global exception handling
* Dynamic filtering using JPA Specifications
* Sorting and pagination
* Application statistics
* JPQL aggregation queries
* Repository integration tests
* Service-layer unit tests
* Controller tests using MockMvc

Filtering was initially implemented using Spring Data JPA derived queries and later refactored to JPA Specifications. This allows multiple optional filters to be combined dynamically without maintaining separate queries for every possible filter combination.

Application statistics are implemented using JPQL with joins, grouping, counting, and aggregation. Repository integration tests verify that these queries produce the expected results against the test database, while service tests isolate and verify business logic using Mockito.

Controller endpoints are tested using MockMvc, ensuring that request mappings, validation, parameters, responses, and service interactions behave as expected.

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA / Hibernate
* Spring Security
* JWT
* PostgreSQL
* H2 (test database)
* Maven
* JUnit 5
* Mockito
* MockMvc
