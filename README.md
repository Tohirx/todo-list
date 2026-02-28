## Introduction

This project is a secure, user-scoped Todo List REST API built with Spring Boot. The system allows authenticated users to create, update, retrieve, and delete tasks while ensuring strict data isolation — each user can only access their own records.
The application implements session-based authentication, password hashing, request validation, pagination, DTO-based data transfer, and centralized exception handling.

## API Endpoints

Base Path: `/api`

---

### Authentication & User

| Method | Endpoint              | Description                               | Status Codes |
|--------|----------------------|-------------------------------------------|-------------|
| POST   | /auth/register       | Register a new user                       | 201 Created |
| POST   | /auth/login          | Authenticate user (create session)        | 200 OK |
| POST   | /auth/logout         | Invalidate current session                | 200 OK |
| GET    | /users/me            | Retrieve current authenticated user       | 200 OK |
| PATCH  | /users/me            | Update user profile details               | 200 OK |
| PATCH  | /users/me/username   | Update username                           | 200 OK |
| DELETE | /users/me            | Delete authenticated user account         | 204 No Content |

---

### Tasks

| Method | Endpoint               | Description                               | Status Codes |
|--------|-----------------------|-------------------------------------------|-------------|
| POST   | /tasks                | Create a new task                         | 201 Created |
| GET    | /tasks                | Retrieve paginated tasks                  | 200 OK |
| GET    | /tasks/{taskId}       | Retrieve a specific task                  | 200 OK |
| PATCH  | /tasks/{taskId}       | Partially update a task                   | 200 OK |
| DELETE | /tasks/{taskId}       | Delete a task                             | 204 No Content |

---

### Pagination Parameters (GET /tasks)

| Parameter | Type | Description |
|-----------|------|-------------|
| page      | int  | Page number (default: 0) |
| size      | int  | Number of records per page |
| sort      | string | Sorting field and direction |
