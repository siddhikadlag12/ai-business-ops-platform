package com.example.operations_api.controller;

public record CreateRequest(
        String title,
        String category,
        String priority,
        String requester
) {}
