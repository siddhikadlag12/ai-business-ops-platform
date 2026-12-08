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
Class 8 - Backend Routing & Controllers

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
│   │   │   │   ├── controller/
│   │   │   │   │   ├── RequestController.java
│   │   │   │   │   ├── CreateRequest.java
│   │   │   │   │   └── UpdateRequest.java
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
- `OperationsRequest.java`: Stores request ID, title, category, priority, status, and requester.

#### Service Classes
- `UserService.java`: Lists users and finds users by ID.
- `RequestService.java`: Lists, finds, creates, updates, and deletes operations requests.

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

### Class 8: Backend Routing and Controllers

#### Controller and DTO Classes
- `RequestController.java`: Exposes REST API endpoints for request management.
- `CreateRequest.java`: DTO record for creating requests.
- `UpdateRequest.java`: DTO record for updating requests.

#### REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/requests` | Retrieve all requests |
| GET | `/api/requests/{id}` | Retrieve a request by ID |
| POST | `/api/requests` | Create a new request |
| PUT | `/api/requests/{id}` | Update an existing request |
| DELETE | `/api/requests/{id}` | Delete a request |
| GET | `/api/health` | Check backend health |

#### HTTP Status Codes
- `200 OK`: Successful retrieval, update, or deletion.
- `201 Created`: Request successfully created.
- `400 Bad Request`: Invalid request data.
- `404 Not Found`: Requested resource does not exist.
- `500 Internal Server Error`: Unexpected server error.

#### API Testing
Endpoints were tested using Git Bash and `curl`.

Verified scenarios:
- Retrieve all requests.
- Retrieve an existing request.
- Handle a request with an unknown ID.
- Create a new request.
- Reject a request with a blank title.
- Update an existing request.
- Handle an update with an unknown ID.
- Reject an invalid priority.
- Delete an existing request.
- Verify that a deleted request cannot be retrieved.
- Verify that the health endpoint remains operational.

All 11 verification checks passed.

### Overall Current Scope

- The Spring Boot backend runs independently from the existing frontend prototype.
- REST API CRUD endpoints are implemented for operations requests.
- Request data is stored in in-memory ArrayLists.
- Data is not persisted after application restart.
- The frontend form is not yet connected to the backend.
- Database integration, authentication, and AI services are planned for later classes.