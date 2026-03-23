package com.example.ecommerce.cart.dto;

import com.example.ecommerce.products.dto.ProductDTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CartItemDTO(
        Long id,

        int quantity,

        ProductDTO product,

        BigDecimal lineTotal,

        LocalDateTime createdAt
) {
}
