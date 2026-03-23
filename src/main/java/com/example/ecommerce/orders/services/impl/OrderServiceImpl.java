package com.example.ecommerce.orders.services.impl;

import com.example.ecommerce.cart.entity.CartItem;
import com.example.ecommerce.cart.repository.CartItemRepository;
import com.example.ecommerce.common.exceptions.BadRequestException;
import com.example.ecommerce.common.exceptions.ConflictException;
import com.example.ecommerce.common.exceptions.RecordNotFoundException;
import com.example.ecommerce.common.service.AuthenticatedUserResolver;
import com.example.ecommerce.orders.dto.OrderResponseDTO;
import com.example.ecommerce.orders.entity.Order;
import com.example.ecommerce.orders.entity.OrderItem;
import com.example.ecommerce.orders.factory.OrderResponseFactory;
import com.example.ecommerce.orders.repository.OrderRepository;
import com.example.ecommerce.orders.services.OrderService;
import com.example.ecommerce.orders.util.OrderStatus;
import com.example.ecommerce.products.entity.Product;
import com.example.ecommerce.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private static final int IDEMPOTENCY_WINDOW_SECONDS = 10;

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final AuthenticatedUserResolver userResolver;

    @Transactional
    @Override
    public OrderResponseDTO checkout() {
        Long userId = userResolver.getCurrentUserId();

        List<CartItem> cartItems = getValidatedCart(userId);

        Optional<OrderResponseDTO> duplicate = findDuplicateOrder(userId, cartItems);
        if (duplicate.isPresent()) {
            return duplicate.get();
        }

        Order order = createOrder(userId, cartItems);
        orderRepository.save(order);

        deductStock(cartItems);
        cartItemRepository.deleteAllByUserId(userId);

        return OrderResponseFactory.toDTO(order);
    }

    @Override
    public Page<OrderResponseDTO> getOrderHistory(Pageable pageable) {
        Long userId = userResolver.getCurrentUserId();
        return orderRepository.findAllByUserIdOrderByCreatedAtDesc(userId, pageable)
                .map(OrderResponseFactory::toDTO);
    }

    @Override
    public OrderResponseDTO findOrderById(Long orderId) {
        Long userId = userResolver.getCurrentUserId();
        return orderRepository.findByIdAndUserId(orderId, userId)
                .map(OrderResponseFactory::toDTO)
                .orElseThrow(() -> new RecordNotFoundException("Order not found"));
    }

    private List<CartItem> getValidatedCart(Long userId) {
        List<CartItem> cartItems = cartItemRepository.findAllByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new BadRequestException("Cannot checkout with an empty cart");
        }

        List<String> stockErrors = cartItems.stream()
                .filter(item -> item.getQuantity() > item.getProduct().getStock())
                .map(item -> item.getProduct().getStock() == 0
                        ? String.format("'%s' is out of stock", item.getProduct().getName())
                        : String.format("'%s' requested %d but only %d available",
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getProduct().getStock()))
                .toList();

        if (!stockErrors.isEmpty()) {
            throw new ConflictException("Some items are no longer available: " + String.join("; ", stockErrors));
        }

        return cartItems;
    }


    private Order createOrder(Long userId, List<CartItem> cartItems) {
        Order order = new Order();
        order.setUserId(userId);
        order.setStatus(OrderStatus.CONFIRMED);

        List<OrderItem> orderItems = buildOrderItems(order, cartItems);

        BigDecimal totalAmount = orderItems.stream()
                .map(item -> item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setItems(orderItems);
        order.setTotalAmount(totalAmount);

        return order;
    }

    private List<OrderItem> buildOrderItems(Order order, List<CartItem> cartItems) {
        return cartItems.stream()
                .map(cartItem -> {
                    OrderItem orderItem = new OrderItem();
                    orderItem.setOrder(order);
                    orderItem.setProduct(cartItem.getProduct());
                    orderItem.setQuantity(cartItem.getQuantity());
                    orderItem.setUnitPrice(cartItem.getProduct().getPrice());
                    return orderItem;
                })
                .toList();
    }

    private void deductStock(List<CartItem> cartItems) {
        cartItems.forEach(cartItem -> {
            Product product = cartItem.getProduct();
            product.setStock(product.getStock() - cartItem.getQuantity());
            productRepository.save(product);
        });
    }

    private Optional<OrderResponseDTO> findDuplicateOrder(Long userId, List<CartItem> cartItems) {
        LocalDateTime windowStart = LocalDateTime.now().minusSeconds(IDEMPOTENCY_WINDOW_SECONDS);

        return orderRepository
                .findTopByUserIdAndCreatedAtAfterOrderByCreatedAtDesc(userId, windowStart)
                .filter(order -> hasSameItems(order, cartItems))
                .map(OrderResponseFactory::toDTO);
    }

    private boolean hasSameItems(Order order, List<CartItem> cartItems) {
        if (order.getItems().size() != cartItems.size()) return false;

        Map<Long, Integer> orderItemMap = order.getItems().stream()
                .collect(Collectors.toMap(
                        item -> item.getProduct().getId(),
                        OrderItem::getQuantity
                ));

        return cartItems.stream().allMatch(cartItem ->
                orderItemMap.getOrDefault(cartItem.getProduct().getId(), 0)
                        .equals(cartItem.getQuantity())
        );
    }
}
