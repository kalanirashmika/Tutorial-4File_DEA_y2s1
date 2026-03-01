# NSBM Student Hub

A complete Spring Boot application for managing NSBM student records with role-based authentication.

## Features

- **CRUD Operations** – Create, Read, Update, Delete students
- **Pagination & Sorting** – Query students with page, size, sortBy, and direction parameters
- **Role-Based Authentication** – JWT-based security with ROLE_USER and ROLE_ADMIN
- **Password Encryption** – BCrypt hashing for all stored passwords
- **MySQL Database** – Persistent storage with JPA/Hibernate

## Tech Stack

- Java 17
- Spring Boot 3.2.3
- Spring Security with JWT
- Spring Data JPA
- MySQL
- Lombok
- Maven

## Getting Started

### Prerequisites

- Java 17+
- MySQL Server
- Maven

### Setup

1. Create a MySQL database:
   ```sql
   CREATE DATABASE nsbm_student_hub;
   ```

2. Update `src/main/resources/application.properties` with your MySQL credentials.

3. Build and run:
   ```bash
   mvn spring-boot:run
   ```

## API Endpoints

### Authentication

| Method | Endpoint             | Description        | Access |
|--------|----------------------|--------------------|--------|
| POST   | `/api/auth/register` | Register new user  | Public |
| POST   | `/api/auth/login`    | Login & get token  | Public |

### Students

| Method | Endpoint             | Description              | Access     |
|--------|----------------------|--------------------------|------------|
| GET    | `/api/students`      | Get all students (paged) | USER/ADMIN |
| GET    | `/api/students/{id}` | Get student by ID        | USER/ADMIN |
| POST   | `/api/students`      | Create a student         | ADMIN      |
| PUT    | `/api/students/{id}` | Update a student         | ADMIN      |
| DELETE | `/api/students/{id}` | Delete a student         | ADMIN      |

### Pagination & Sorting Parameters

| Parameter   | Default | Description          |
|-------------|---------|----------------------|
| `page`      | 0       | Page number          |
| `size`      | 10      | Items per page       |
| `sortBy`    | id      | Field to sort by     |
| `direction` | asc     | Sort direction (asc/desc) |

**Example:** `GET /api/students?page=0&size=5&sortBy=gpa&direction=desc`

## Sample Requests

### Register (Admin)
```json
POST /api/auth/register
{
    "username": "admin",
    "password": "admin123",
    "roles": ["ROLE_ADMIN"]
}
```

### Login
```json
POST /api/auth/login
{
    "username": "admin",
    "password": "admin123"
}
```

### Create Student (with Bearer token)
```json
POST /api/students
Authorization: Bearer <token>
{
    "name": "John Doe",
    "email": "john@nsbm.ac.lk",
    "batch": "22.1",
    "gpa": 3.75
}
```
