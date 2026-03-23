package com.example.ecommerce.orders.services;

import com.example.ecommerce.orders.dto.OrderResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderResponseDTO checkout();

    Page<OrderResponseDTO> getOrderHistory(Pageable pageable);

    OrderResponseDTO findOrderById(Long orderId);
}
