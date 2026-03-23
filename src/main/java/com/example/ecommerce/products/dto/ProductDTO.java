package com.example.ecommerce.products.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductDTO(
        @NotNull
        @NotBlank
        String name,

        @NotNull
        @NotBlank
        String description,

        BigDecimal price,

        long stock,

        Boolean inStock,

        String category,

        LocalDateTime createdAt
) {
}
