package com.example.ecommerce.products.repository;

import com.example.ecommerce.products.dto.ProductFiltersDTO;
import com.example.ecommerce.products.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {

    public static Specification<Product> byFilters(ProductFiltersDTO filters) {
        return Specification
                .where(byCategory(filters.category()))
                .and(byMinPrice(filters.minPrice()))
                .and(byMaxPrice(filters.maxPrice()));
    }

    private static Specification<Product> byCategory(String category) {
        return (root, query, cb) -> category == null || category.isBlank()
                ? null
                : cb.like(cb.lower(root.get("category")), "%" + category.toLowerCase() + "%");
    }

    private static Specification<Product> byMinPrice(Double minPrice) {
        return (root, query, cb) -> minPrice == null
                ? null
                : cb.greaterThanOrEqualTo(root.get("price"), minPrice);
    }

    private static Specification<Product> byMaxPrice(Double maxPrice) {
        return (root, query, cb) -> maxPrice == null
                ? null
                : cb.lessThanOrEqualTo(root.get("price"), maxPrice);
    }
}