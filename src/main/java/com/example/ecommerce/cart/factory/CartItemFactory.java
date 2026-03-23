package com.example.ecommerce.cart.factory;

import com.example.ecommerce.cart.dto.CartItemDTO;
import com.example.ecommerce.cart.entity.CartItem;
import com.example.ecommerce.products.factory.ProductFactory;

import java.math.BigDecimal;

public class CartItemFactory {
    public static CartItemDTO toDTO(CartItem cartItem) {
        BigDecimal unitPrice = cartItem.getProduct().getPrice();
        BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(cartItem.getQuantity()));

        return new CartItemDTO(
                cartItem.getId(),
                cartItem.getQuantity(),
                ProductFactory.toDTO(cartItem.getProduct()),
                subtotal,
                cartItem.getCreatedAt()
        );
    }
}
