package com.example.ecommerce.products.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ProductDTO(
        @NotNull
        @NotBlank
        String name,

        @NotNull
        @NotBlank
        String description,

        double price,

        long stock,

        boolean inStock,

        String category,

        LocalDateTime createdAt
) {
}
