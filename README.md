# Banking Microservices Learning Project

Five independent Spring Boot 3.4.5 / Java 21 applications:

1. user-service (8081)
2. account-service (8082)
3. transaction-service (8083)
4. payment-service (8084)
5. notification-service (8085)

Uses Maven, `application.properties`, MySQL, OpenFeign and Kafka.

## Important scope note

This is the initial project foundation, not yet a complete banking implementation. It provides five independently buildable Spring Boot services, health/info endpoints, initial Feign client interfaces, Kafka wiring examples, Dockerfiles and local Docker Compose infrastructure. Domain APIs, full persistence entities/repositories, OAuth/JWT, gRPC, robust Kafka event contracts, transactional outbox, and production deployment configuration will be implemented in subsequent guided steps.

The first three services have separate MySQL schemas: `user_db`, `account_db`, `transaction_db`. Payment and Notification are initially stateless. We will add dedicated persistence if their requirements need it. This preserves service data ownership without sharing schemas.

## Prerequisites

- JDK 21 (optional for running/building outside Docker)
- Docker Desktop with Compose
- Postman or curl

## Start the complete local foundation

From the project root:

```bash
docker compose up --build
```

The first build downloads Maven/Java images and dependencies and may take several minutes.

Check service endpoints:

- http://localhost:8081/actuator/health
- http://localhost:8082/actuator/health
- http://localhost:8083/actuator/health
- http://localhost:8084/actuator/health
- http://localhost:8085/actuator/health

Service info endpoints:

- http://localhost:8081/api/user/info
- http://localhost:8082/api/account/info
- http://localhost:8083/api/transaction/info
- http://localhost:8084/api/payment/info
- http://localhost:8085/api/notification/info

Stop:

```bash
docker compose down
```

Delete local database and Kafka volumes (destructive):

```bash
docker compose down -v
```

## Dockerfile explanation

Each service has a multi-stage Dockerfile. Every instruction has a comment immediately above it:

- `FROM ... AS build`: selects Maven + Java 21 image for compiling.
- `WORKDIR`: chooses a directory inside the image.
- `COPY pom.xml`: copies the Maven descriptor first for dependency-layer caching.
- `RUN mvn dependency:go-offline`: downloads dependencies.
- `COPY src`: copies service source files.
- `RUN mvn clean package`: compiles, tests and packages the JAR.
- Second `FROM`: starts a clean, smaller Java 21 runtime image.
- Second `WORKDIR`: sets the runtime working directory.
- `COPY --from=build`: copies only the built JAR from the build stage.
- `EXPOSE`: documents the container listening port.
- `ENTRYPOINT`: starts the Spring Boot JAR.

## Important production warnings

The Compose file is for local learning only:
- Kafka is a single-node broker, not production HA.
- MySQL has a local development password; never reuse it in AWS.
- Hibernate `ddl-auto=update` is for early learning; use Flyway/Liquibase migrations in production.
- The Feign interfaces demonstrate service URL wiring; full business APIs will be implemented as we progress.
- Do not use this starter foundation for real customer data or real money movement.
