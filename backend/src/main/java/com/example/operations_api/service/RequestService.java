package com.example.operations_api.service;

import java.util.ArrayList;
import java.util.List;

import com.example.operations_api.model.OperationsRequest;

public class RequestService {

    private final List<OperationsRequest> requests = new ArrayList<>();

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

    public List<OperationsRequest> listRequests() {
        return new ArrayList<>(requests);
    }

    public OperationsRequest createRequest(
            String title,
            String category,
            String priority,
            String requester) {

        requireText(title, "Title");
        requireText(category, "Category");
        requireText(priority, "Priority");

        if (!List.of("Low", "Medium", "High").contains(priority)) {
            throw new IllegalArgumentException(
                    "Priority must be Low, Medium or High");
        }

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

    private void requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    field + " is required");
        }
    }
}