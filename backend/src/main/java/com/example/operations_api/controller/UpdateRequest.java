package com.example.operations_api.controller;

public record UpdateRequest(
        String title,
        String category,
        String priority,
        String status,
        String requester
) {}
