# Calculator Spring Boot

A Spring Boot 3.4.3 REST API demonstrating Redis caching, Oracle DB with Spring Data JPA and HikariCP, all running in a Docker Compose devcontainer.

## Tech Stack

- Java 21, Spring Boot 3.4.3, Maven
- Spring Data JPA + HikariCP (Oracle Free 23)
- Spring Data Redis + `@Cacheable` (Redis 7)
- Docker Compose devcontainer

## API Endpoints

### Calculator

All calculator endpoints accept POST with JSON body `{"a": <int>, "b": <int>}`.

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/calculator/add` | Addition (cached) |
| POST | `/api/calculator/subtract` | Subtraction (cached) |
| POST | `/api/calculator/multiply` | Multiplication (cached) |
| POST | `/api/calculator/divide` | Division (cached) |

### History

| Method | Endpoint | Params | Description |
|--------|----------|--------|-------------|
| GET | `/api/history` | `operation` (optional) | List calculation history |

### Actuator

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/actuator/health` | Health check |

## Getting Started

### Devcontainer (Recommended)

1. Open the project in VS Code
2. Reopen in Container (Ctrl+Shift+P → "Dev Containers: Reopen in Container")
3. Docker Compose starts Redis and Oracle automatically
4. Run the app:
   ```bash
   ./mvnw spring-boot:run
   ```

### Local Development

Requires Redis and Oracle running locally. Update `application.properties` with your connection details.

```bash
./mvnw spring-boot:run
```

### Run Tests

```bash
./mvnw test
```

## Project Structure

```
src/main/java/dev/norrapat/testproject/
├── CalculatorApplication.java          # Entry point
├── calculator/
│   ├── Calculator.java                 # Business logic with @Cacheable
│   ├── CalculationRequest.java         # JSON request DTO
│   └── CalculatorController.java       # POST REST endpoints
├── history/
│   ├── CalculationHistory.java         # JPA entity
│   ├── CalculationHistoryRepository.java
│   ├── CalculationHistoryService.java
│   └── CalculationHistoryController.java
└── config/
    └── RedisConfig.java                # Cache manager with 10-min TTL

.devcontainer/
├── devcontainer.json                   # VS Code devcontainer config
├── docker-compose.yml                  # Redis + Oracle services
└── oracle-init/
    └── 01-init.sql                     # DB schema init script
```

## Configuration

Key settings in `application.properties`:

| Property | Value | Description |
|----------|-------|-------------|
| `spring.datasource.url` | `jdbc:oracle:thin:@oracle-db:1521/FREEPDB1` | Oracle connection |
| `spring.datasource.hikari.maximum-pool-size` | `10` | HikariCP max connections |
| `spring.data.redis.host` | `redis` | Redis hostname (docker-compose service) |
| `spring.cache.type` | `redis` | Cache backed by Redis |
| `spring.jpa.hibernate.ddl-auto` | `update` | Auto-create/update schema |
