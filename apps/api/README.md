# API application foundation

Spring Boot 4.2.0, Java 25 and Maven application foundation. Spring Security is deny-by-default: only liveness/readiness health endpoints are public; all other routes remain unavailable until an identity issuer, verified token claims, role/permission matrix and tenant policy are approved.

The first Flyway migration adds only organization and external-identity membership primitives. It stores no password, session, token or provider secret. The `role_code` is opaque and is not an authorization policy. The local profile applies PostgreSQL migrations; the test profile uses H2 only for application-context tests and does not prove PostgreSQL migration behavior.

## Local setup

Install Java 25 and Maven 3.9.16, copy `.env.example` to an untracked `.env`, set a unique local database password, and start `docker compose up -d postgres`. Then run `mvn -f apps/api/pom.xml spring-boot:run -Dspring-boot.run.profiles=local`. Run `mvn -f apps/api/pom.xml verify` for unit/context checks.

The current host has Java 25 and Node.js/npm, but Maven and Docker are absent. Do not use live credentials or data in this local setup.
