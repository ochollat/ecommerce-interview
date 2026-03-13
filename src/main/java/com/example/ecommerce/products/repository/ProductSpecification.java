package com.example.ecommerce.products.repository;

import com.example.ecommerce.products.dto.ProductFiltersDTO;
import com.example.ecommerce.products.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {
    public static Specification<Product> byFilters(ProductFiltersDTO filters) {
        return Specification.where(byCategory(filters.category()))
                .and(byPriceRange(filters.minPrice(), filters.maxPrice()))
    }

    public static Specification<Product> byCategory(String category) {
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.like(root.get("category"), "%" + category + "%"));
    }

    public static Specification<Product> byPriceRange(Double minPrice, Double maxPrice) {
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.between(root.get("price"), minPrice, maxPrice));
    }
}
