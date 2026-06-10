# Task Manager API

A secure **Task Management REST API** built with **Spring Boot 3**, **Spring Security**, **JWT Authentication**, **Spring Data JPA**, and **H2 Database**.


# Project Structure

```
src/main/java/com/example/taskmanager

├── config
├── controller
├── dto
├── model
├── exception
├── repository
├── security
├── service
└── TaskManagerApplication.java
```

---

# How to Run the Project

## Prerequisites

- Java 21+
- Maven 3.9+

Verify installation:

```bash
java -version
mvn -version
```

---

## Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/task-manager-api.git
```

```bash
cd task-manager-api
```

---

## Run the project

Using Maven:

```bash
mvn spring-boot:run
```

The application starts on:

```
http://localhost:8080
```

---

# Environment Variables

The application uses the following environment variables.

| Variable       | Description                            | Default             |
| -------------- | -------------------------------------- | ------------------- |
| JWT_SECRET     | Secret key used for signing JWT tokens | myVeryLongSecretKey |
| JWT_EXPIRATION | Token expiration time (milliseconds)   | 86400000            |

Example:

Linux/macOS

```bash
export JWT_SECRET=myVeryLongSecretKeyForJwtAuthentication123456789
export JWT_EXPIRATION=86400000
```

Windows CMD

```cmd
set JWT_SECRET=myVeryLongSecretKeyForJwtAuthentication123456789
set JWT_EXPIRATION=86400000
```

Or configure them inside `application.yml`.

---

# H2 Database

H2 Console:

```
http://localhost:8080/h2-console
```

Connection:

```
JDBC URL:
jdbc:h2:mem:taskdb

Username:
sa

Password:
(empty)
```

---

# Swagger API Documentation

Swagger UI:

```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:

```
http://localhost:8080/v3/api-docs
```

After logging in, click the **Authorize** button in Swagger and enter:

```
Bearer YOUR_JWT_TOKEN
```

to access protected endpoints.

---

# API Endpoints

## Authentication

### Register

```
POST /auth/register
```

Request

```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

---

### Login

```
POST /auth/login
```

Request

```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

Returns:

```json
{
  "token": "eyJhbGc..."
}
```

---

## Tasks

Requires JWT Authentication.

### Create Task

```
POST /tasks
```

### Get All Tasks

```
GET /tasks
```

### Get Task By ID

```
GET /tasks/{id}
```

### Update Task

```
PUT /tasks/{id}
```

### Delete Task

```
DELETE /tasks/{id}
```

---

# Security

- Passwords are encrypted using BCrypt.
- Authentication is JWT-based.
- All `/tasks/**` endpoints require authentication.
- Users can only access their own tasks.
- Unauthorized requests return HTTP 401.
- Missing resources return HTTP 404.

---

# HTTP Status Codes

| Code | Description           |
| ---- | --------------------- |
| 200  | OK                    |
| 201  | Created               |
| 400  | Bad Request           |
| 401  | Unauthorized          |
| 404  | Not Found             |
| 500  | Internal Server Error |

---
