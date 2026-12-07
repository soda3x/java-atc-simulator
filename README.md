# Java ATC Training Simulator

A synthetic, simulation-only Java 21/Spring Boot application for training and software demonstrations.

## Safety boundary

This system does not provide live aircraft data, operational routing, or automated ATC clearances. It must not be connected to operational control networks or used for real-world separation decisions.

## Run

```bash
mvn spring-boot:run
```

Open `http://localhost:8080`.

Credentials:
- trainee / training
- supervisor / supervision

With PostgreSQL:

```bash
mvn package
 docker compose up --build
```
