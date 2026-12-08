
package com.example.operations_api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.example.operations_api.model.OperationsRequest;
import com.example.operations_api.service.RequestService;

@RestController
@RequestMapping("/api/requests")
public class RequestController {

    private final RequestService service = new RequestService();

    // GET all requests
    @GetMapping
    public ResponseEntity<?> list() {
        return ResponseEntity.ok(service.listRequests());
    }

    // GET request by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.findRequestById(id));
        } catch (IllegalArgumentException error) {
            return ResponseEntity.status(404).body(error.getMessage());
        }
    }

    // POST create a new request
    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateRequest body) {
        try {
            OperationsRequest created = service.createRequest(
                    body.title(),
                    body.category(),
                    body.priority(),
                    body.requester()
            );

            return ResponseEntity.status(201).body(created);

        } catch (IllegalArgumentException error) {
            return ResponseEntity.status(400).body(error.getMessage());
        }
    }

    // PUT update an existing request
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable int id,
            @RequestBody UpdateRequest body) {

        try {
            OperationsRequest updated = service.updateRequest(
                    id,
                    body.title(),
                    body.category(),
                    body.priority(),
                    body.status(),
                    body.requester()
            );

            return ResponseEntity.ok(updated);

        } catch (IllegalArgumentException error) {
            int code = error.getMessage().equals("Request not found")
                    ? 404 : 400;

            return ResponseEntity.status(code).body(error.getMessage());
        }
    }

    // DELETE a request
    @DeleteMapping("/{id}")
    public ResponseEntity<?> remove(@PathVariable int id) {

        if (!service.deleteRequest(id)) {
            return ResponseEntity.status(404).body("Request not found");
        }

        return ResponseEntity.ok("Deleted");
    }
}
