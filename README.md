## Job Application Tracker

A backend REST API for managing and tracking job applications. The project was built to practice building a complete Spring Boot application with authentication, security, CRUD operations, and querying features.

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
- **Sorting**
    - Supports Spring Data sorting, for example:
      `?sort=salary,desc`
    - Multiple sorting criteria are supported.
- **Pagination**
    - Uses Spring Data `Pageable`
    - Supports page, size, and sorting together:
      `?page=0&size=10&sort=salary,desc`

### Current Status

The CRUD, authentication, security, filtering, sorting, and pagination features are implemented using Spring Data JPA derived queries. The next step is to refactor the filtering logic using **JPA Specifications** to make the dynamic queries cleaner and easier to maintain.
