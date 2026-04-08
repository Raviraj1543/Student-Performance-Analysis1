# Student Performance Analysis — Backend

Spring Boot REST API with MySQL for the Student Performance Analysis system.

## Tech Stack
- **Java 17** + **Spring Boot 3.2**
- **MySQL 8** + **Spring Data JPA**
- **Maven** build tool

## Quick Start

### Prerequisites
- JDK 17+
- Maven 3.6+
- MySQL 8+ (MySQL Workbench)

### Setup
1. Make sure MySQL is running on `localhost:3306`
2. Update `src/main/resources/application.properties` if your MySQL password is different from `root`
3. Run: `mvn spring-boot:run`
4. Server starts at `http://localhost:8080`

### Default Users (auto-seeded)
| Role | Login ID | Password |
|------|----------|----------|
| Admin | admin@school.edu | admin123 |
| Faculty | faculty@school.edu | faculty123 |
| Student | STU1-001 to STU1-015 | student123 |

### API Endpoints
- `POST /api/auth/login` — Login
- `POST /api/auth/signup` — Register
- `GET /api/auth/users` — All users
- `GET/POST/PUT/DELETE /api/students` — Student CRUD
- `GET/POST/PUT/DELETE /api/performance` — Performance CRUD
- `GET /api/performance/student/{id}` — Student performance
- `GET /api/performance/average/{id}` — Student average
- `GET /api/performance/weak/{id}` — Weak subject
