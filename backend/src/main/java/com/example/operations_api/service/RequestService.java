
package com.example.operations_api.service;

import java.util.List;

import com.example.operations_api.dto.ListRequestsQuery;
import com.example.operations_api.dto.RequestPage;
import com.example.operations_api.model.OperationsRequest;
import com.example.operations_api.repository.RequestRepository;

public class RequestService {

    private final RequestRepository repository = new RequestRepository();

    private static final List<String> PRIORITIES =
            List.of("Low", "Medium", "High");

    private static final List<String> STATUSES =
            List.of("Open", "In progress", "Completed");

    // Find a request by ID
    public OperationsRequest findRequestById(int id) {
        OperationsRequest found = repository.findById(id);

        if (found == null) {
            throw new IllegalArgumentException("Request not found");
        }

        return found;
    }

    // List requests with filters and pagination
    public RequestPage listRequests(ListRequestsQuery q) {
        String status = q.status();
        String priority = q.priority();

        if (q.page() < 1) {
            throw new IllegalArgumentException("page must be >= 1");
        }

        if (q.limit() < 1 || q.limit() > 50) {
            throw new IllegalArgumentException("limit must be 1 to 50");
        }

        if (status != null && !STATUSES.contains(status)) {
            throw new IllegalArgumentException("Invalid status filter");
        }

        if (priority != null && !PRIORITIES.contains(priority)) {
            throw new IllegalArgumentException("Invalid priority filter");
        }

        var result = repository.query(
                status, priority, q.page(), q.limit());

        int pages = (int) Math.ceil(
                (double) result.total() / q.limit());

        return new RequestPage(
                result.items(), q.page(), q.limit(),
                result.total(), pages);
    }

    // Create a new request
    public OperationsRequest createRequest(
            String title, String category,
            String priority, String requester) {

        requireText(title, "Title");
        requireText(category, "Category");
        requireText(priority, "Priority");
        checkPriority(priority);

        return repository.add(new OperationsRequest(
                repository.nextId(),
                title.trim(),
                category.trim(),
                priority,
                "Open",
                requester));
    }

    // Update an existing request
    public OperationsRequest updateRequest(
            int id, String title, String category,
            String priority, String status, String requester) {

        OperationsRequest current = findRequestById(id);

        requireText(title, "Title");
        requireText(category, "Category");
        requireText(priority, "Priority");
        checkPriority(priority);

        if (status != null && !STATUSES.contains(status)) {
            throw new IllegalArgumentException("Invalid status");
        }

        return repository.replace(current, new OperationsRequest(
                id,
                title.trim(),
                category.trim(),
                priority,
                status != null ? status : current.getStatus(),
                requester != null ? requester : current.getRequester()));
    }

    // Delete an existing request
    public void deleteRequest(int id) {
        repository.deleteById(findRequestById(id).getId());
    }

    // Validate priority
    private void checkPriority(String priority) {
        if (!PRIORITIES.contains(priority)) {
            throw new IllegalArgumentException(
                    "Priority must be Low, Medium or High");
        }
    }

    // Validate required text fields
    private void requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " is required");
        }
    }
}
