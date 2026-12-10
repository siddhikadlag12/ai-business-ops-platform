package com.example.operations_api.dto;

public record ApiError(
        String code,
        String message
) {}