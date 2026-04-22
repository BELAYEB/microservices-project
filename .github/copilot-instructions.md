# Copilot Instructions for `microservices-project`

## Build, test, and lint commands

This repository is a Maven multi-module project (Java 17, Spring Boot 4.0.3, Spring Cloud 2025.1.0).

- Build all modules:
  - `mvn clean install`
- Compile all modules without tests:
  - `mvn -DskipTests compile`
- Run all tests:
  - `mvn test`
- Run tests for one module:
  - `mvn -pl discovery test`
  - Replace `discovery` with `auth`, `course`, `evaluation`, `exam`, `gateway`, `school`, or `student`
- Run a single test class:
  - `mvn -pl discovery test -Dtest=DiscoveryApplicationTests`
  - Example for another module: `mvn -pl auth test -Dtest=AuthApplicationTests`
- Run a single test method:
  - `mvn -pl auth test -Dtest=AuthApplicationTests#contextLoads`
- Start a single service:
  - `mvn -pl gateway spring-boot:run`
- CI:
  - GitHub Actions workflow at `.github/workflows/ci.yml` runs `mvn -B test` on push/PR.

Linting: no dedicated lint plugin/config (Checkstyle/Spotless/PMD) is configured in the Maven files.

## High-level architecture

- **Top-level layout:** the root `pom.xml` is an aggregator for `auth`, `course`, `discovery`, `evaluation`, `exam`, `gateway`, `school`, and `student`.
- **Service discovery:** `discovery` runs Eureka server on `:8761`; other services are Eureka clients.
- **Edge routing and auth propagation:** `gateway` runs on `:8222` and routes `/api/v1/**` paths to backend services using `lb://...` routes. It validates JWT and forwards identity/role via `X-User-Name` and `X-User-Role` headers.
- **Authentication service:** `auth` provides `/api/v1/auth/register` and `/api/v1/auth/login`, issues JWT containing username + role, and shares the same JWT secret shape as gateway (`jwt.secret`).
- **Domain services:** `student`, `school`, `course`, `exam`, `evaluation` are CRUD-style Spring MVC + JPA services with individual MySQL schemas and `ddl-auto: update`.
- **Cross-service composition:** `school` uses OpenFeign (`StudentClient`) to call student endpoints and build aggregate responses (`FullSchoolResponse`).
- **Cross-service composition:** `school` and `evaluation` use OpenFeign clients resolved through Eureka service discovery (`students`), not fixed gateway URLs.
- **Typical runtime order:** start `discovery` first, then backend services, then `gateway`.

## Key conventions in this codebase

- **Header-based RBAC behind gateway:** backend authorization relies on `X-User-Role` header set by gateway, with method-based policy in `RoleInterceptor` (`GET` allowed for authenticated role, `POST/PUT` for `ADMIN|TEACHER`, `DELETE` for `ADMIN`).
- **Layering pattern is consistent:** `controller -> service (interface + impl) -> repository`, with explicit mapper components for DTO/entity conversion; avoid placing mapping logic directly in services/controllers.
- **DTO and entity style:** DTOs and entities are mutable Lombok classes (`@Data`, `@Builder`, etc.), not Java records.
- **Path style convention:** endpoints use kebab-case path variables (e.g., `/{student-id}`, `/school/{school-id}`), and all service APIs are under `/api/v1/...`.
- **Input boundary enforcement:** write endpoints use `@Valid` DTO payloads with Jakarta Bean Validation annotations on `*Request` classes.
- **Error handling pattern:** services throw `EntityNotFoundException` / `IllegalArgumentException`; modules with `GlobalExceptionHandler` map these to structured HTTP responses.
- **Service naming matters:** gateway route URIs, `spring.application.name`, and Feign configuration must stay aligned when adding/renaming services.
- **Route alignment requirement:** keep gateway path predicates aligned with downstream controller base paths (for example, evaluation is `/api/v1/evaluations/**`).
