
package com.example.operations_api.service;

import java.util.ArrayList;
import java.util.List;

import com.example.operations_api.model.OperationsRequest;

public class RequestService {

    private final List<OperationsRequest> requests = new ArrayList<>();

    // Constructor: sample request
    public RequestService() {
        requests.add(new OperationsRequest(
                101,
                "Laptop request",
                "IT support",
                "High",
                "Open",
                "Asha Rao"
        ));
    }

    // GET all requests
    public List<OperationsRequest> listRequests() {
        return new ArrayList<>(requests);
    }

    // GET request by ID
    public OperationsRequest findRequestById(int id) {
        return requests.stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Request not found"));
    }

    // CREATE a new request
    public OperationsRequest createRequest(
            String title,
            String category,
            String priority,
            String requester) {

        requireText(title, "Title");
        requireText(category, "Category");
        requireText(priority, "Priority");
        validatePriority(priority);

        OperationsRequest created = new OperationsRequest(
                requests.size() + 101,
                title.trim(),
                category.trim(),
                priority,
                "Open",
                requester
        );

        requests.add(created);
        return created;
    }

    // UPDATE an existing request
    public OperationsRequest updateRequest(
            int id,
            String title,
            String category,
            String priority,
            String status,
            String requester) {

        requireText(title, "Title");
        requireText(category, "Category");
        requireText(priority, "Priority");
        validatePriority(priority);

        OperationsRequest current = findRequestById(id);

        OperationsRequest updated = new OperationsRequest(
                id,
                title.trim(),
                category.trim(),
                priority,
                status,
                requester
        );

        requests.set(requests.indexOf(current), updated);
        return updated;
    }

    // DELETE a request
    public boolean deleteRequest(int id) {
        return requests.removeIf(item -> item.getId() == id);
    }

    // Validate required text fields
    private void requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    field + " is required");
        }
    }

    // Validate priority
    private void validatePriority(String priority) {
        if (!List.of("Low", "Medium", "High").contains(priority)) {
            throw new IllegalArgumentException(
                    "Priority must be Low, Medium or High");
        }
    }
}
