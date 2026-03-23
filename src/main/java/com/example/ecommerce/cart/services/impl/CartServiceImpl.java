package com.example.ecommerce.cart.services.impl;

import com.example.ecommerce.cart.dto.CartItemRequestDTO;
import com.example.ecommerce.cart.dto.CartItemUpdateDTO;
import com.example.ecommerce.cart.dto.CartResponseDTO;
import com.example.ecommerce.cart.entity.CartItem;
import com.example.ecommerce.cart.factory.CartResponseFactory;
import com.example.ecommerce.cart.repository.CartItemRepository;
import com.example.ecommerce.cart.services.CartService;
import com.example.ecommerce.common.exceptions.BadRequestException;
import com.example.ecommerce.common.exceptions.RecordNotFoundException;
import com.example.ecommerce.common.service.AuthenticatedUserResolver;
import com.example.ecommerce.products.entity.Product;
import com.example.ecommerce.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final AuthenticatedUserResolver userResolver;

    @Override
    public CartResponseDTO getCart() {
        Long userId = userResolver.getCurrentUserId();
        List<CartItem> items = cartItemRepository.findAllByUserId(userId);
        return CartResponseFactory.toDTO(items);
    }

    @Override
    public CartResponseDTO addItem(CartItemRequestDTO request) {
        Long userId = userResolver.getCurrentUserId();

        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new RecordNotFoundException("Product not found"));

        if (product.getStock() <= 0) {
            throw new BadRequestException("Product is out of stock");
        }

        int alreadyInCart = cartItemRepository
                .findByUserIdAndProductId(userId, product.getId())
                .map(CartItem::getQuantity)
                .orElse(0);

        int newTotalQuantity = alreadyInCart + request.quantity();

        if (newTotalQuantity > product.getStock()) {
            throw new BadRequestException(
                    "Insufficient stock. Available: " + product.getStock() + ", In cart: " + alreadyInCart
            );
        }

        CartItem cartItem = cartItemRepository
                .findByUserIdAndProductId(userId, product.getId())
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + request.quantity());
                    return existing;
                })
                .orElseGet(() -> {
                    CartItem newItem = new CartItem();
                    newItem.setUserId(userId);
                    newItem.setProduct(product);
                    newItem.setQuantity(request.quantity());
                    return newItem;
                });

        cartItemRepository.save(cartItem);

        return getCart();
    }

    @Override
    public CartResponseDTO updateItem(Long cartItemId, CartItemUpdateDTO request) {
        Long userId = userResolver.getCurrentUserId();

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .filter(item -> item.getUserId().equals(userId))
                .orElseThrow(() -> new RecordNotFoundException("Cart item not found"));

        if (request.quantity() == 0) {
            cartItemRepository.delete(cartItem);
            return getCart();
        }

        cartItem.setQuantity(request.quantity());
        cartItemRepository.save(cartItem);
        return getCart();
    }

    @Override
    @Transactional
    public CartResponseDTO removeItem(Long cartItemId) {
        Long userId = userResolver.getCurrentUserId();

        cartItemRepository.findById(cartItemId)
                .filter(item -> item.getUserId().equals(userId))
                .orElseThrow(() -> new RecordNotFoundException("Cart item not found"));

        cartItemRepository.deleteById(cartItemId);
        return getCart();
    }

    @Override
    @Transactional
    public void clearCart() {
        cartItemRepository.deleteAllByUserId(userResolver.getCurrentUserId());
    }

}
