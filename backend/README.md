# Claims Fraud Detection System - Backend (Java Spring Boot)

This is the backend Spring Boot 3.2.3 application for the Claims Fraud Detection System.

## Architecture Highlights
- **Layered Architecture**: `controller`, `service`, `repository`, `entity`, `dto`, `mapper`, `validation`, `fraud`, `notification`, `exception`, `config`, `util`.
- **Configurable Fraud Rule Engine**: Rules configured in `src/main/resources/fraud-rules.json`.
- **Database Support**: MicroSoft SQL Server (Production/Profile) with H2 database in-memory fallback for instant out-of-the-box local execution.
- **REST & OpenAPI**: Springdoc OpenAPI / Swagger UI integrated at `/swagger-ui.html`.

## How to Run Locally

### Prerequisites
- Java 17 or higher
- Maven (or Maven wrapper)

### Command
```bash
cd backend
mvn spring-boot:run
```

Swagger UI Documentation: `http://localhost:8080/swagger-ui.html`
API Base URL: `http://localhost:8080/api`
H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:claimsdb`, User: `sa`, Pass: `password`)
