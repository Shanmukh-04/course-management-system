# Course Management System – Spring Boot REST API

## Project Overview
Developed a RESTful API for managing course information using Spring Boot, Java, and MySQL. The application supports course CRUD operations, validation, exception handling, pagination, sorting, and searching.

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Swagger / OpenAPI
- JUnit 5, Mockito, MockMvc
- Postman

## Features
- Create, retrieve, update, and delete courses.
- Store course information in MySQL using Spring Data JPA.
- Validate course names and prices.
- Handle exceptions globally with meaningful API responses.
- Implement pagination and sorting.
- Search courses by name and filter by price.
- Document REST APIs using Swagger/OpenAPI.
- Test controller and service layers using JUnit and Mockito.

## How to Run the Project

1. Clone or download this repository.
2. Configure your MySQL database.
3. Set the following environment variables:
  spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/sbms}
  spring.datasource.username=${DB_USERNAME:root}
  spring.datasource.password=${DB_PASSWORD}
4. Run the application:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

## Run Tests

```powershell
.\mvnw.cmd clean test
```

**Test Results:** 30 tests passed, 0 failures, 0 errors.

## API Documentation

After starting the application, open:

`http://localhost:8080/swagger-ui/index.html`

## Author
**Shanmukh Bandaru**

GitHub: https://github.com/Shanmukh-04
