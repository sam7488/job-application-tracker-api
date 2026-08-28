## Job Application Tracker

A backend REST API for managing and tracking job applications. The project was built to practice building a complete Spring Boot application with authentication, security, CRUD operations, and dynamic querying.

### What's Included

- **CRUD operations** for the main entities:
  - User
  - Job Application
  - Job
  - Company

- **Authentication & Security**
  - User registration and login
  - Secured endpoints
  - User-specific access to job applications

- **Layered architecture**
  - Controllers for handling HTTP requests
  - Services for business logic
  - Repositories for database access
  - DTOs and mappers for API responses

- **Job application filtering**
  - Filter by application status
  - Company name
  - Job title
  - Location
  - Employment type
  - Work mode
  - Application date range
  - Salary range

- **Dynamic querying**
  - Uses **Spring Data JPA Specifications**
  - Optional filters can be combined dynamically
  - Supports filtering across related entities such as Job and Company

- **Sorting**
  - Supports Spring Data sorting, for example:
    `?sort=salary,desc`
  - Multiple sorting criteria are supported:
    `?sort=salary,desc&sort=applicationDate,asc`

- **Pagination**
  - Uses Spring Data `Pageable`
  - Supports page, size, and sorting together:
    `?page=0&size=10&sort=salary,desc`
- **JPQL**
  - Query for statistics of job Application
  - Uses JPQL for total application count
  - Uses JPQL for Applications count by status, company, work-mode, employment-type

### Current Status

The project currently has complete CRUD operations, authentication, security, filtering, sorting, and pagination.

Filtering was initially implemented using Spring Data JPA derived queries and later refactored to **JPA Specifications** to support dynamic combinations of optional filters in a cleaner and more maintainable way.

Added Job Application statistics such as total application count, application count by status, company etc using JPQL.
