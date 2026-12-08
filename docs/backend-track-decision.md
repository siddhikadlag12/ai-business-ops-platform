
# Backend Track Decision

Backend track: Java + Spring Boot

Reason: Selected Java + Spring Boot for Class 6 following the teacher's instructions.

JDK version: 23.0.2
Java project version: 21
Framework: Spring Boot 4.0.11-SNAPSHOT
Build tool: Maven
Packaging: Jar
Port: 8080
API base path: /api
Health route: GET /api/health

## Verification

The backend starts locally using the Maven Wrapper.

The health endpoint returns HTTP 200 OK with:

{
  "status": "UP",
  "service": "operations-request-tracker-api"
}
