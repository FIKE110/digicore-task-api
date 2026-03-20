# Task Management API

A simple RESTful API built with Spring Boot for managing users and their tasks.

## Tech Stack

- Java 17
- Spring Boot 4.0.4
- Maven
- H2 in-memory database
- Lombok
- Springdoc OpenAPI (Swagger)

## Project Structure

```
src/main/java/com/fortune/digicore_task_api/
├── config/
├── controller/
├── dto/
├── entity/
├── exception/
├── repository/
└── DigicoreTaskApiApplication.java
```

## What It Does

**Users**
- POST /users - Create a new user
- GET /users/{id} - Get user details

**Tasks**
- POST /tasks - Create a task for a user
- GET /tasks/user/{userId} - Get all tasks for a user (paginated)
- PUT /tasks/{id}/status - Update task status

## Build

```bash
./mvnw clean package
```

## Run

```bash
./mvnw spring-boot:run
```

Server runs at `http://localhost:8080`

## Swagger UI

Open `http://localhost:8080/swagger-ui.html` to test all endpoints.

## Examples

Create user:
```json
POST /users
{ "name": "John", "email": "john@test.com" }
```

Create task:
```json
POST /tasks
{ "title": "Buy groceries", "description": "Milk, eggs, bread", "userId": 1 }
```

Update status:
```json
PUT /tasks/1/status
{ "status": "COMPLETED" }
```

List tasks:
```
GET /tasks/user/1?page=0&size=10
```

## Notes

- Uses H2 in-memory database (data resets on restart)
- Email validation included
- Returns proper 404 when user or task not found
- Pagination supported on tasks endpoint
- Unit tests included (4 tests passing)

## Run Tests

```bash
./mvnw test
```

## Assumptions & Design Decisions

- No authentication required for this assignment
- Tasks always belong to a user
- In-memory database chosen for simplicity (easy to run, no setup needed)
- Pagination added to handle large number of tasks
- Lombok used to reduce boilerplate code
- DTOs separate from entities for input validation control
- Service layer added for better testability
- Unit tests use Mockito for testing service layer