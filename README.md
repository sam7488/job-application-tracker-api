# Job Application Tracker

A backend REST API for managing and tracking job applications. The project was built to practice building a complete Spring Boot application with authentication, authorization, CRUD operations, and dynamic database querying.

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
  * Implemented using **JPQL aggregation queries**

* **Testing**

  * Service-layer unit tests using Mockito
  * Repository integration tests using `@DataJpaTest`
  * JPQL queries tested against an embedded test database
  * Controller tests using MockMvc
  * Validation and security behavior tested
  * Successful and failure scenarios covered
  * Repository query results, filtering, aggregation, and statistics tested


## Current Status

The project is complete with CRUD operations, JWT authentication, role-based authorization, validation, exception handling, dynamic filtering, sorting, pagination, application statistics, and automated tests.

Filtering was initially implemented using Spring Data JPA derived queries and later refactored to **JPA Specifications**. This allows multiple optional filters to be combined dynamically without maintaining separate queries for every possible filter combination.

Application statistics are implemented using **JPQL** with joins, grouping, counting, and aggregation. Repository integration tests verify these queries against a test database, while service-layer tests use Mockito to isolate and test business logic.

Controller endpoints are tested using **MockMvc**, including validation, authentication, authorization, and both successful and failure scenarios.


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

