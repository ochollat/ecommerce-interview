package com.example.ecommerce.cart.dto;

import jakarta.validation.constraints.NotNull;

public record CartItemRequestDTO(
        @NotNull
        Long productId,

        int quantity
) {
}
