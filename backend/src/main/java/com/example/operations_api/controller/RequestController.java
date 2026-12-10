
package com.example.operations_api.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.example.operations_api.dto.*;
import com.example.operations_api.model.OperationsRequest;
import com.example.operations_api.service.RequestService;

@RestController
@RequestMapping("/api/requests")
public class RequestController {

    private final RequestService service = new RequestService();

    // GET all requests with filters and pagination
    @GetMapping
    public ResponseEntity<?> list(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String priority,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int limit) {

        try {
            return ResponseEntity.ok(service.listRequests(
                    new ListRequestsQuery(status, priority, page, limit)));
        } catch (IllegalArgumentException error) {
            return fail(error);
        }
    }

    // GET request by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.findRequestById(id));
        } catch (IllegalArgumentException error) {
            return fail(error);
        }
    }

    // POST create a new request
    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateRequest body) {
        try {
            OperationsRequest created = service.createRequest(
                    body.title(), body.category(),
                    body.priority(), body.requester());

            return ResponseEntity.status(201).body(created);
        } catch (IllegalArgumentException error) {
            return fail(error);
        }
    }

    // PUT update an existing request
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable int id,
            @RequestBody UpdateRequest body) {

        try {
            return ResponseEntity.ok(service.updateRequest(
                    id, body.title(), body.category(),
                    body.priority(), body.status(), body.requester()));
        } catch (IllegalArgumentException error) {
            return fail(error);
        }
    }

    // DELETE a request
    @DeleteMapping("/{id}")
    public ResponseEntity<?> remove(@PathVariable int id) {
        try {
            service.deleteRequest(id);
            return ResponseEntity.ok(Map.of("message", "Deleted"));
        } catch (IllegalArgumentException error) {
            return fail(error);
        }
    }

    // Common error response
    private ResponseEntity<ApiError> fail(
            IllegalArgumentException error) {

        boolean missing =
                "Request not found".equals(error.getMessage());

        return ResponseEntity.status(missing ? 404 : 400).body(
                new ApiError(
                        missing ? "NOT_FOUND" : "VALIDATION_ERROR",
                        error.getMessage()));
    }

    // Handle malformed JSON and invalid number parameters
    @ExceptionHandler({
            HttpMessageNotReadableException.class,
            MethodArgumentTypeMismatchException.class
    })
    public ResponseEntity<ApiError> badInput(Exception error) {
        return ResponseEntity.badRequest().body(
                new ApiError(
                        "VALIDATION_ERROR",
                        "Malformed JSON or number"));
    }

    // Handle unexpected server errors safely
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> unexpected(Exception error) {
        return ResponseEntity.status(500).body(
                new ApiError(
                        "INTERNAL_ERROR",
                        "Unexpected server error"));
    }
}
