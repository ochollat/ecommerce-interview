package com.example.ecommerce.orders.dto;

import com.example.ecommerce.products.dto.ProductDTO;

import java.math.BigDecimal;

public record OrderItemDTO(
        ProductDTO product,
        int quantity,
        BigDecimal unitPrice,
        BigDecimal subtotal
) {
}
