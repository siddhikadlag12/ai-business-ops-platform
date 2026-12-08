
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
Class 7 - Backend Models, Services & Validation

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
│   │   │   │   ├── model/
│   │   │   │   │   ├── User.java
│   │   │   │   │   └── OperationsRequest.java
│   │   │   │   ├── service/
│   │   │   │   │   ├── UserService.java
│   │   │   │   │   └── RequestService.java
│   │   │   │   ├── OperationsApiApplication.java
│   │   │   │   └── HealthController.java
│   │   │   └── resources/
│   │   └── test/
│   │       └── java/com/example/operations_api/
│   │           ├── OperationsApiApplicationTests.java
│   │           └── ServiceLayerTests.java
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

### Class 7: Backend Models and Service Layer

#### Model Classes
- `User.java`: Stores user ID, name, email, and role.
- `OperationsRequest.java`: Stores request details, priority, status, and requester.

#### Service Classes
- `UserService.java`: Lists users and finds users by ID.
- `RequestService.java`: Lists requests and creates new requests.

#### Validation
- Title, category, and priority are required.
- Allowed priorities: Low, Medium, High.
- Invalid input throws `IllegalArgumentException`.

#### Testing
- `ServiceLayerTests.java`
- `OperationsApiApplicationTests.java`
- Total tests: 8
- Passed: 8
- Failures: 0
- Errors: 0

#### Current Scope
- Services use in-memory ArrayLists.
- Data is not persisted after application restart.
- HTTP routes and controllers will be implemented in Class 8.
- Database integration, authentication, and AI services are planned for later classes.

### Overall Current Scope

The Spring Boot backend runs independently from the existing frontend prototype.

The frontend form is not yet connected to the backend.

Database integration, authentication, and AI services are planned for later classes.
