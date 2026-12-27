# Smart Crime Analytics Portal: REST API

A Spring Boot REST API over the portal's PostgreSQL schema. The web app does not use it yet.

> **No authentication.** Every endpoint is open, and `/auth/login` is a stub for the demo. Run it on your own machine only.

**Stack:** Java 21, Spring Boot 3.2, Spring Web, Spring Data JPA, PostgreSQL, Maven

## Run it

You need JDK 21, Maven 3.8 or newer, and a PostgreSQL database with [`../supabase/schema.sql`](../supabase/schema.sql) applied. Hibernate does not create the tables (`ddl-auto=none`).

| Variable | Default | Purpose |
|---|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/postgres` | JDBC address |
| `DB_USERNAME` | `postgres` | Database user |
| `DB_PASSWORD` | none | Database password (required) |
| `CORS_ALLOWED_ORIGINS` | `http://localhost:3000` | Browser origins allowed to call the API, comma-separated |

```bash
mvn spring-boot:run      # http://localhost:8080
mvn clean package        # builds target/*.jar
```

## Endpoints

All paths start with `/api/v1`.

| Path | Resource |
|---|---|
| `/auth` | Demo login, current user |
| `/users` | User roster |
| `/firs` | FIRs, and `PATCH /firs/{id}/status` |
| `/crimes` | Crime records |
| `/criminals` | Suspect profiles |
| `/evidence` | Evidence, and `/evidence/case/{caseId}` |
| `/notes` | Investigation notes, and `/notes/case/{caseId}` |
| `/victims`, `/witnesses` | People linked to a case |
| `/alerts` | Pattern alerts, and `PATCH /alerts/{id}/status` |
| `/audit` | Audit log |

## Structure

```
controller/   REST endpoints
service/      interfaces, with implementations in service/impl
repository/   Spring Data JPA repositories
model/        JPA entities
dto/          request and response shapes
exception/    one handler for all API errors
config/       CORS, and fictional sample records added on first start
```
