
package com.example.operations_api.dto;

public record ListRequestsQuery(
        String status,
        String priority,
        int page,
        int limit
) {}
