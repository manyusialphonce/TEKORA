# TEKORA API (`apps/api`)

Spring Boot modular-monolith API foundation for Phase 05. It exposes actuator health probes only; every other route is denied by default. No authentication mechanism, product endpoint, provider integration or customer data flow is implemented.

## Requirements

- JDK 25 (`java.version` is set in `pom.xml`)
- Maven 3.9.16 or later
- PostgreSQL 18.7 for local migration work (see root `compose.yaml`)

## Commands

```sh
# from the repository root
docker compose up -d postgres        # requires Docker
mvn -f apps/api/pom.xml verify       # unit + security smoke tests (H2)
mvn -f apps/api/pom.xml spring-boot:run -Dspring-boot.run.profiles=local
```

## Configuration

- Datasource: `TEKORA_DB_URL`, `TEKORA_DB_USER`, `TEKORA_DB_PASSWORD` (see root `.env.example`). There is no committed usable password.
- Migration: `src/main/resources/db/migration/V1__organization_and_membership.sql` (Flyway).
- Security: `SecurityConfig` permits `/actuator/health` and its probe subpaths only.

## Honest limits

- The H2 test profile validates context and security behavior only; it does not validate PostgreSQL SQL compatibility.
- The PostgreSQL migration test (`PostgresMigrationTest`) runs only when `TEKORA_TEST_DB_URL` is set (CI service container).
- No identity issuer, roles, tokens or tenant enforcement at endpoints exist yet.
