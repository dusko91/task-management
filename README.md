# Task Management

A simple task management app for creating, completing, renaming, and deleting tasks.

## Tech Stack

- **Backend:** Java 17, Spring Boot 3.5, Spring Data JPA, Lombok
- **Database:** PostgreSQL 16
- **Frontend:** React, Vite
- **Build:** Maven (JAR)
- **Containerization:** Docker

## Running locally with Docker Compose

Use the provided script to build and start everything with Docker Compose:

```bash
./run-local.sh
```

This builds the frontend, packages the Spring Boot app, builds a Docker image, and starts the app alongside PostgreSQL.

The app is available at `http://localhost:8080`.

## Running locally (backend + frontend separately)

**Terminal 1 — start the database:**
```bash
docker compose up postgres
```

**Terminal 2 — backend:**
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local -Dskip.frontend=true
```

**Terminal 3 — frontend:**
```bash
cd frontend && npm install && npm run dev
```

The backend is available at `http://localhost:8080` and the frontend at `http://localhost:5173`.
