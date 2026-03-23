package com.example.ecommerce.cart.services;

import com.example.ecommerce.cart.dto.CartItemRequestDTO;
import com.example.ecommerce.cart.dto.CartItemUpdateDTO;
import com.example.ecommerce.cart.dto.CartResponseDTO;

public interface CartService {

    CartResponseDTO getCart();

    CartResponseDTO addItem(CartItemRequestDTO request);

    CartResponseDTO updateItem(Long cartItemId, CartItemUpdateDTO request);

    CartResponseDTO removeItem(Long cartItemId);

    void clearCart();

}
