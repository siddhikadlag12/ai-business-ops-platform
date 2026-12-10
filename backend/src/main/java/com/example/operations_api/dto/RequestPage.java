package com.example.operations_api.dto;

import java.util.List;
import com.example.operations_api.model.OperationsRequest;

public record RequestPage(
        List<OperationsRequest> items,
        int page,
        int limit,
        int total,
        int totalPages
) {}