package com.example.ecommerce.orders.repository;

import com.example.ecommerce.orders.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findAllByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    Optional<Order> findByIdAndUserId(Long orderId, Long userId);

    Optional<Order> findTopByUserIdAndCreatedAtAfterOrderByCreatedAtDesc(Long userId, LocalDateTime windowStart);
}
