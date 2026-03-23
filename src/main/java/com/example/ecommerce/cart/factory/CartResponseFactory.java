package com.example.ecommerce.cart.factory;

import com.example.ecommerce.cart.dto.CartItemDTO;
import com.example.ecommerce.cart.dto.CartResponseDTO;
import com.example.ecommerce.cart.entity.CartItem;

import java.math.BigDecimal;
import java.util.List;

public class CartResponseFactory {
    public static CartResponseDTO toDTO(List<CartItem> cartItems) {
        List<CartItemDTO> items = cartItems.stream()
                .map(CartItemFactory::toDTO)
                .toList();

        BigDecimal totalPrice = items.stream()
                .map(CartItemDTO::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CartResponseDTO(items, totalPrice);
    }
}
