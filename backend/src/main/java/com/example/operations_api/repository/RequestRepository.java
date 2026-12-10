
package com.example.operations_api.repository;

import java.util.*;
import com.example.operations_api.model.OperationsRequest;

public class RequestRepository {

    private final List<OperationsRequest> requests = new ArrayList<>();

    // Constructor: sample requests
    public RequestRepository() {
        requests.add(new OperationsRequest(
                101, "Laptop request", "IT support",
                "High", "Open", "Asha Rao"));

        requests.add(new OperationsRequest(
                102, "Email access", "IT support",
                "Medium", "In progress", "Ravi Shah"));

        requests.add(new OperationsRequest(
                103, "Desk repair", "Facilities",
                "Low", "Completed", "Ravi Shah"));
    }

    // Find a request by ID
    public OperationsRequest findById(int id) {
        return requests.stream()
                .filter(r -> r.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Generate the next available ID
    public int nextId() {
        return requests.stream()
                .mapToInt(request -> request.getId())
                .max()
                .orElse(100) + 1;
    }

    // Add a request
    public OperationsRequest add(OperationsRequest request) {
        requests.add(request);
        return request;
    }

    // Replace an existing request
    public OperationsRequest replace(
            OperationsRequest oldRequest,
            OperationsRequest updatedRequest) {
        requests.set(requests.indexOf(oldRequest), updatedRequest);
        return updatedRequest;
    }

    // Delete a request
    public void deleteById(int id) {
        requests.removeIf(r -> r.getId() == id);
    }

    // Result of a paginated query
    public record PageResult(
            List<OperationsRequest> items,
            int total) {}

    // Filter and paginate requests
    public PageResult query(
            String status,
            String priority,
            int page,
            int limit) {

        List<OperationsRequest> filtered = requests.stream()
                .filter(r -> status == null || status.isBlank()
                        || r.getStatus().equals(status))
                .filter(r -> priority == null || priority.isBlank()
                        || r.getPriority().equals(priority))
                .toList();

        int total = filtered.size();
        int start = (page - 1) * limit;

        if (start >= total) {
            return new PageResult(List.of(), total);
        }

        int end = Math.min(start + limit, total);

        return new PageResult(filtered.subList(start, end), total);
    }
}
