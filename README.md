# Student Course Management System

A full-stack backend built with **Java, Spring Boot, Spring Data JPA (Hibernate), and MySQL**, exposing
RESTful APIs to manage students, courses, enrollments, and grades — secured with role-based access control
(ADMIN / STUDENT).

## Features

- RESTful CRUD APIs for Students, Courses, and Grades
- Many-to-many student ↔ course enrollment
- Spring Data JPA + Hibernate for the persistence layer (auto DDL, entity relationships, transactional service methods)
- Role-based access control (ADMIN, STUDENT) via Spring Security (HTTP Basic)
- Bean Validation on all incoming requests
- Global exception handling with consistent JSON error responses
- Swagger / OpenAPI docs at `/swagger-ui.html`
- Health check endpoint at `/actuator/health` (used by Docker/cloud health checks)
- Dockerized with a multi-stage build; `docker-compose.yml` spins up the app + MySQL together
- Profile-based configuration: `local` (H2, zero setup) vs `docker` (MySQL, env-var driven)

## Tech Stack

Java 17 · Spring Boot 3 · Spring Data JPA · Hibernate · Spring Security · MySQL · H2 · Maven · Docker

## Project Structure

```
src/main/java/com/shanmukh/scms/
├── controller/    REST controllers
├── service/       Business logic (transactional)
├── repository/    Spring Data JPA repositories
├── model/         JPA entities (Student, Course, Grade, AppUser)
├── dto/           Request DTOs with validation
├── exception/     Custom exceptions + global handler
└── config/        Security config, data seeder
```

## Running Locally (no Docker, no MySQL needed)

Uses an in-memory H2 database — good for quick local testing.

```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080` with profile `local` (the default).
A default admin user is seeded on first run:

- **username:** `admin`
- **password:** `admin123`

Try it:
```bash
curl -u admin:admin123 http://localhost:8080/api/students
```

API docs: `http://localhost:8080/swagger-ui.html`
H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:scmsdb`)

## Running with Docker (MySQL included)

This is the setup that demonstrates containerization end-to-end.

```bash
docker compose up --build
```

This builds the app image (multi-stage Dockerfile) and starts it alongside a MySQL 8 container.
The app waits for MySQL's health check before starting. Once up:

```bash
curl -u admin:admin123 http://localhost:8080/api/students
```

To run the app image standalone (pointing at your own MySQL instance):

```bash
docker build -t scms-app .
docker run -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=docker \
  -e DB_HOST=<your-mysql-host> \
  -e DB_PORT=3306 \
  -e DB_NAME=scms \
  -e DB_USER=scms_user \
  -e DB_PASSWORD=scms_password \
  scms-app
```

## Deploying for Free (Render example)

1. Push this repo to GitHub.
2. On [Render](https://render.com), create a **New Web Service** → connect your GitHub repo.
3. Render will detect the `Dockerfile` automatically. Set:
   - **Environment:** Docker
   - **Health check path:** `/actuator/health`
4. Add a managed MySQL instance (Render, PlanetScale, or Railway all have free/low-cost tiers) and set these environment variables on the web service:
   - `SPRING_PROFILES_ACTIVE=docker`
   - `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD` (from your managed DB)
5. Deploy. Render provides the `PORT` env var automatically; the app already reads it (`server.port: ${PORT:8080}`).

The same steps work on **Railway** (native Dockerfile support, one-click MySQL plugin) or **AWS App Runner / Elastic Beanstalk** using the same Docker image.

## Sample API Calls

```bash
# Register a student user
curl -X POST http://localhost:8080/api/auth/register/student \
  -H "Content-Type: application/json" \
  -d '{"username":"jane","password":"pass123","email":"jane@example.com"}'

# Create a course (admin only)
curl -u admin:admin123 -X POST http://localhost:8080/api/courses \
  -H "Content-Type: application/json" \
  -d '{"code":"CS101","title":"Intro to Programming","credits":4}'

# Create a student record
curl -u admin:admin123 -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Jane","lastName":"Doe","email":"jane@example.com"}'

# Enroll student (id=1) in course (id=1)
curl -u admin:admin123 -X POST http://localhost:8080/api/students/1/courses/1

# Record a grade
curl -u admin:admin123 -X POST http://localhost:8080/api/grades \
  -H "Content-Type: application/json" \
  -d '{"studentId":1,"courseId":1,"score":91.5}'
```

## Notes

- `ddl-auto: update` is used for convenience in both profiles; for a real production system this would be replaced with versioned migrations (Flyway/Liquibase).
- HTTP Basic auth is used for simplicity; a JWT-based flow would be the next step for a public-facing deployment.
