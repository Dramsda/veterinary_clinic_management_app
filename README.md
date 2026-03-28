# Pet Owner Management System — Microservices Architecture

A full-stack application for managing owners and their animals, built with a microservices architecture using Spring Boot, Angular, and PostgreSQL, containerized with Docker.

## Tech Stack

**Angular** · **Spring Boot** · **PostgreSQL** · **Docker**

## Architecture

Each service has its own isolated database (Database-per-Service pattern). Services communicate synchronously via REST — `wlasciciel-service` calls `zwierze-service` on owner create/delete to maintain data consistency.

```
┌─────────────────────────────────────────────────────┐
│                  Angular Frontend :80                │
└───────────────┬─────────────────────────────────────┘
                │
    ┌───────────▼──────────┐     ┌────────────────────┐
    │  wlasciciel-service  │────▶│  zwierze-service   │
    │      :8080           │     │      :8081         │
    └───────────┬──────────┘     └─────────┬──────────┘
                │                          │
    ┌───────────▼──────────┐     ┌─────────▼──────────┐
    │    wlasciciel-db     │     │    zwierze-db      │
    │   PostgreSQL :5432   │     │  PostgreSQL :5433  │
    └──────────────────────┘     └────────────────────┘
```

## API Documentation (Swagger UI)

Both services expose interactive API documentation via Swagger UI:

- **wlasciciel-service:** http://localhost:8080/swagger-ui/index.html
- **zwierze-service:** http://localhost:8081/swagger-ui/index.html

> Available only when the services are running.

## API Reference

### Owner Service (`wlasciciel-service` — port 8080)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/wlasciciel` | Get all owners |
| `GET` | `/api/wlasciciel/{id}` | Get owner by ID |
| `POST` | `/api/wlasciciel` | Create owner (syncs to zwierze-service) |
| `PUT` | `/api/wlasciciel/{id}` | Update owner |
| `DELETE` | `/api/wlasciciel/{id}` | Delete owner (cascades to animals) |

### Animal Service (`zwierze-service` — port 8081)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/zwierze` | Get all animals |
| `GET` | `/api/zwierze/{id}` | Get animal by ID |
| `PUT` | `/api/zwierze/{id}` | Update animal |
| `DELETE` | `/api/zwierze/{id}` | Delete animal |
| `GET` | `/api/wlasciciel/{id}/zwierzeta` | Get all animals for owner |
| `POST` | `/api/wlasciciel/{id}/zwierzeta` | Create animal for owner |
| `DELETE` | `/api/wlasciciel/{id}/zwierzeta/{idZw}` | Delete specific animal of owner |

## Getting Started

### Prerequisites

- Java
- Docker Desktop
- Maven (or use the included Maven Wrapper)

### Build & Run

**1. Build JAR artifacts**

```bash
cd wlasciciel-service && ./mvnw package -DskipTests
cd ../zwierze-service && ./mvnw package -DskipTests
```

**2. Build Docker images**

```bash
docker build -t spring-wlasciciel ./wlasciciel-service
docker build -t spring-zwierze ./zwierze-service
docker build -t angular ./angular2
```

**3. Run with Docker Compose**

```bash
docker-compose up
```

The application will be available at **http://localhost**

```bash
docker-compose down   # stop and remove containers
```
