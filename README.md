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
Class 10 - Backend Testing & Code Review

## Backend Architecture

### Selected Backend Track
- Language: Java
- Framework: Spring Boot 4.0.10 (temporary; originally specified as 4.0.11-SNAPSHOT)
- Build Tool: Maven
- Java Project Version: 21
- Installed JDK: 23.0.2
- Port: 8080

**Version note:** Spring Boot 4.0.11-SNAPSHOT was unavailable from the configured public snapshot repository. Version 4.0.10 is being used temporarily so development can continue.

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
│   │   │   │   │   └── RequestController.java
│   │   │   │   ├── dto/
│   │   │   │   │   ├── ApiError.java
│   │   │   │   │   ├── CreateRequest.java
│   │   │   │   │   ├── ListRequestsQuery.java
│   │   │   │   │   ├── RequestPage.java
│   │   │   │   │   └── UpdateRequest.java
│   │   │   │   ├── model/
│   │   │   │   │   ├── User.java
│   │   │   │   │   └── OperationsRequest.java
│   │   │   │   ├── repository/
│   │   │   │   │   └── RequestRepository.java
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

### Run Automated Tests

From the project root:

```bash
cd backend
./mvnw test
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

### Class 8: Backend Routing and Controllers

#### Controller and DTO Classes
- `RequestController.java`: Exposes REST API endpoints for request management.
- `CreateRequest.java`: DTO record for creating requests.
- `UpdateRequest.java`: DTO record for updating requests.

#### REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/requests` | Retrieve requests |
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

### Class 9: Service Layer, Filtering, Pagination and Error Handling

#### Architecture
- `RequestRepository.java`: Manages the in-memory collection of operations requests.
- `RequestService.java`: Handles business logic, validation, filtering, pagination, and CRUD operations.
- `RequestController.java`: Handles HTTP requests and responses.

The application follows a layered architecture:

`Controller → Service → Repository → Data`

#### New DTO Classes
- `ListRequestsQuery.java`: Holds filtering and pagination parameters.
- `ApiError.java`: Provides a consistent error response.
- `RequestPage.java`: Provides paginated request results and metadata.

#### Filtering and Pagination
- Filter requests by status.
- Filter requests by priority.
- Combine status and priority filters.
- Default page: 1.
- Default limit: 5.
- Maximum limit: 50.
- Response includes items, page, limit, total, and totalPages.

Example:

`GET /api/requests?status=Open&priority=High&page=1&limit=5`

#### Error Handling
- Invalid page and limit values return HTTP 400.
- Invalid status and priority filters return HTTP 400.
- Missing request IDs return HTTP 404.
- Malformed JSON and invalid numeric parameters return HTTP 400.
- Unexpected server errors return a safe HTTP 500 response.

Example error response:

```json
{
  "code": "VALIDATION_ERROR",
  "message": "Invalid priority filter"
}
```

#### Class 9 Testing Results
- Automated tests: 10
- Passed: 10
- Failures: 0
- Errors: 0
- Manual API verification included filtering, pagination, validation, creating, retrieving, updating, deleting, malformed JSON, and invalid ID handling.

### Class 10: Backend Testing and Code Review

#### Testing Framework
- JUnit 5
- Maven test execution using `./mvnw test`

#### Automated Testing Results
- Total automated tests: 15
- Passed: 15
- Failures: 0
- Errors: 0
- Skipped: 0
- Build result: `BUILD SUCCESS`

#### Service Test Coverage
The `ServiceLayerTests.java` file covers:

- Listing users.
- Finding users by ID.
- Handling missing user IDs.
- Listing operations requests.
- Creating a request with default Open status.
- Rejecting blank request titles.
- Rejecting invalid priorities.
- Filtering requests by status.
- Filtering requests by priority.
- Combining status and priority filters.
- Rejecting invalid page numbers.
- Rejecting limits greater than 50.
- Returning empty results for pages beyond the available data.
- Handling missing request IDs.

The `OperationsApiApplicationTests.java` file verifies that the Spring Boot application context loads successfully.

#### Code Review Notes

- Controller delegates business operations to the service layer.
- Controller does not directly access the repository.
- Service layer handles validation, filtering, pagination, and business rules.
- Repository manages in-memory request data.
- API errors use a consistent `code` and `message` structure.
- Pagination responses include `items`, `page`, `limit`, `total`, and `totalPages`.
- Unexpected server errors return a safe error response.

**Improvement identified:**
- The controller currently creates `RequestService` directly using `new RequestService()`.
- Spring dependency injection would improve dependency management and testability.
- This is recorded as a future improvement and has not yet been implemented.

#### Known Limitations
- Request data is stored in memory and resets after application restart.
- Database integration is not implemented.
- Authentication and authorization are not implemented.
- Frontend integration is not completed.
- AI services are planned for future development.

### Overall Current Scope

- The Spring Boot backend runs independently from the existing frontend prototype.
- REST API CRUD endpoints are implemented for operations requests.
- Filtering and pagination are implemented.
- Consistent API error responses are implemented.
- Automated service tests cover important business rules and edge cases.
- Code review observations have been documented.
- Request data is stored in in-memory collections.
- Data is not persisted after application restart.
- The frontend is not yet connected to the backend.
- Database integration, authentication, and AI services are planned for later classes.