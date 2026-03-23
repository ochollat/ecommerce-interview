package com.example.ecommerce.orders.repository;

import com.example.ecommerce.orders.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
