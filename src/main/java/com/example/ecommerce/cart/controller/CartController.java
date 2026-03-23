package com.example.ecommerce.cart.controller;

import com.example.ecommerce.cart.dto.CartItemRequestDTO;
import com.example.ecommerce.cart.dto.CartItemUpdateDTO;
import com.example.ecommerce.cart.dto.CartResponseDTO;
import com.example.ecommerce.cart.services.CartService;
import com.example.ecommerce.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public ApiResponse<CartResponseDTO> getCart() {
        return ApiResponse.success(cartService.getCart(), "Cart retrieved");
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ApiResponse<CartResponseDTO> addItem(@Valid @RequestBody CartItemRequestDTO cartItemRequestDTO) {
        return ApiResponse.success(cartService.addItem(cartItemRequestDTO), "Item added to cart");
    }

    @PatchMapping("/{itemId}")
    public ApiResponse<CartResponseDTO> updateItem(
            @PathVariable Long itemId,
            @Valid @RequestBody CartItemUpdateDTO request) {
        return ApiResponse.success(cartService.updateItem(itemId, request), "Cart updated");
    }

    @DeleteMapping("/{itemId}")
    public ApiResponse<CartResponseDTO> removeItem(@PathVariable Long itemId) {
        return ApiResponse.success(cartService.removeItem(itemId), "Item removed");
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void clearCart() {
        cartService.clearCart();
    }
}

