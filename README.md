# Student Management System

A REST API for managing students, departments, courses, and student profiles. The application is built with Java, Spring Boot, Spring Data JPA, and MySQL. It demonstrates entity relationships, request/response DTOs, repository-backed persistence, and centralized exception handling.

## Technology stack

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- MySQL
- Maven
- Lombok

## Domain model

| Entity | Table | Fields | Relationships |
|---|---|---|---|
| `Student` | `students` | `id`, `name`, `profile` | One-to-one with `Profile`; many-to-one with `Department` |
| `Profile` | `profiles` | `id`, `description` | Referenced by one `Student` |
| `Department` | `departments` | `id`, `departmentName` | One-to-many with `Student` and `Course` |
| `Course` | `courses` | `id`, `courseName` | Many-to-one with `Department` |

`departmentName` and `courseName` are unique. Foreign keys are stored on the owning sides: `students.profile_id`, `students.department_id`, and `courses.department_id`.

### Relationship diagram

```mermaid
erDiagram
    DEPARTMENT ||--o{ STUDENT : has
    DEPARTMENT ||--o{ COURSE : offers
    STUDENT ||--|| PROFILE : has

    DEPARTMENT {
        BIGINT id PK
        VARCHAR departmentName UK
    }
    STUDENT {
        BIGINT id PK
        VARCHAR name
        BIGINT profile_id FK
        BIGINT department_id FK
    }
    PROFILE {
        BIGINT id PK
        VARCHAR description
    }
    COURSE {
        BIGINT id PK
        VARCHAR courseName UK
        BIGINT department_id FK
    }
```

### JPA relationship settings

| Mapping | Configured on | Cascade | Fetch type |
|---|---|---|---|
| `Student` → `Profile` (`@OneToOne`) | `Student.profile` | `PERSIST`, `REMOVE` | `EAGER` (JPA default) |
| `Student` → `Department` (`@ManyToOne`) | `Student.department` | None specified | `EAGER` (JPA default) |
| `Department` → `Student` (`@OneToMany`) | `Department.students` | `REMOVE` | `LAZY` (JPA default) |
| `Department` → `Course` (`@OneToMany`) | `Department.courses` | `REMOVE` | `LAZY` (JPA default) |
| `Course` → `Department` (`@ManyToOne`) | `Course.department` | None specified | `LAZY` (explicitly configured) |

**Cascade notes:** Removing a department cascades removal to its associated students and courses. Persisting a student cascades persistence to its profile; removing a student cascades removal to its profile. Other cascade operations are not configured. Cascade is not the same as fetch behavior: cascade controls which persistence operations propagate, while fetch controls when related data is loaded.

## REST API

The controllers expose these routes. The application does not configure a custom API prefix, so paths are relative to the server root (for example, `http://localhost:8080`).

| Method | Path | Parameters / body | Success response |
|---|---|---|---|
| `POST` | `/departments` | JSON body: `DepartmentRequest` | `201 Created`, `DepartmentResponse` |
| `GET` | `/departments/{id}` | Path variable `id` | `200 OK`, `DepartmentResponse` |
| `DELETE` | `/departments/{id}` | Path variable `id` | `200 OK`, message string |
| `POST` | `/students?deptId={departmentId}` | JSON body: `StudentRequest` | `201 Created`, `StudentResponse` |
| `GET` | `/students/{id}` | Path variable `id` | `200 OK`, `StudentResponse` |
| `DELETE` | `/students/{id}` | Path variable `id` | `200 OK`, message string |
| `POST` | `/courses?deptId={departmentId}` | JSON body: `CourseRequest` | `201 Created`, `CourseResponse` |
| `GET` | `/courses/{id}` | Path variable `id` | `200 OK`, `CourseResponse` |
| `DELETE` | `/courses/{id}` | Path variable `id` | `200 OK`, message string |

There are no collection/list or update routes in the current controllers.

### Example requests

Create a department:

```http
POST /departments
Content-Type: application/json

{
  "departmentName": "Computer Science"
}
```

Create a student in an existing department (the profile object is part of the request body):

```http
POST /students?deptId=1
Content-Type: application/json

{
  "name": "Asha Kumar",
  "profile": {
    "description": "Undergraduate student"
  }
}
```

Create a course in an existing department:

```http
POST /courses?deptId=1
Content-Type: application/json

{
  "courseName": "Data Structures"
}
```

## Run locally

### Prerequisites

- Java 25
- MySQL
- Maven (or use the included Maven Wrapper)

Create a MySQL database named `student_db`, then configure the connection in `src/main/resources/application.properties`. The checked-in sample currently uses `root` for both username and password; change these values to match your local setup and avoid using sample credentials outside local development.

Start the application from the repository root:

```bash
./mvnw spring-boot:run
```

On Windows, use:

```bat
mvnw.cmd spring-boot:run
```

The API is available at `http://localhost:8080`. Hibernate is configured with `ddl-auto=update` and SQL logging is enabled in the current application properties; review these settings before deploying to production.

## Project layout

```text
src/main/java/org/example/student_management_system/
├── controller/       # REST controllers
├── dtos/             # Request and response DTOs
├── exceptions/       # Domain exceptions
├── handleexceptions/ # Global exception handler
├── mappers/          # Entity/DTO mapping
├── model/            # JPA entities
├── repository/       # Spring Data repositories
└── service/          # Application services
```

## Postman

The repository includes Postman request definitions under `postman/collections` for students, departments, and courses.
