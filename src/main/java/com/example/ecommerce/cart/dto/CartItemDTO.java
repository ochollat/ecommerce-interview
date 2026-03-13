package com.example.ecommerce.cart.dto;

import com.example.ecommerce.products.dto.ProductDTO;

import java.time.LocalDateTime;

public record CartItemDTO(
        Long id,

        Long quantity,

        ProductDTO product,

        LocalDateTime addedAt
) {
}
