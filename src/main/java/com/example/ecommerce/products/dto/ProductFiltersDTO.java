package com.example.ecommerce.products.dto;

public record ProductFiltersDTO(
        String category,
        Double minPrice,
        Double maxPrice
) {
}
