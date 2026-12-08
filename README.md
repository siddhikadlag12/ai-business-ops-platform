
# AI-Powered Business Operations Platform

## Purpose
A beginner-friendly prototype for tracking business operations requests.

## MVP
- Dashboard summary
- Demo login screen
- User-management table
- New operations request form
- Request list with sample data

## Team
| Name | Role |
|---|---|
| Add name | Product Owner |

## Current Class
Class 6 - Backend Track & Application Architecture

## Backend Architecture

### Selected Backend Track
- Language: Java
- Framework: Spring Boot 4.0.11-SNAPSHOT
- Build Tool: Maven
- Java Project Version: 21
- Installed JDK: 23.0.2
- Port: 8080

### Project Structure

```text
ai-business-ops-platform/
├── src/
│   ├── index.html
│   ├── login.html
│   └── users.html
├── css/
├── js/
├── data/
├── docs/
│   └── backend-track-decision.md
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/operations_api/
│   │   │   │   ├── OperationsApiApplication.java
│   │   │   │   └── HealthController.java
│   │   │   └── resources/
│   │   └── test/
│   ├── .mvn/
│   ├── mvnw
│   ├── mvnw.cmd
│   └── pom.xml
└── README.md
```

### Health API

- Method: GET
- Endpoint: `/api/health`
- Local URL: http://localhost:8080/api/health
- Expected status: HTTP 200 OK

Response:

```json
{
  "status": "UP",
  "service": "operations-request-tracker-api"
}
```

### Run the Backend

From the project root:

```bash
cd backend
./mvnw spring-boot:run
```

### Current Scope

The Spring Boot backend runs independently from the existing frontend prototype.

The frontend form is not yet connected to the backend.

Database integration, authentication, and AI services are planned for later classes.
