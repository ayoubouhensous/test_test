package com.example.inventeryservice.commenApi.dto;

public record CreateProductDTO(
        String name,
        double price,
        int quantity,
        String categoryId
) {}