package com.example.ecommerce.orders.factory;

import com.example.ecommerce.orders.dto.OrderItemDTO;
import com.example.ecommerce.orders.dto.OrderResponseDTO;
import com.example.ecommerce.orders.entity.Order;

import java.util.List;

public class OrderResponseFactory {
    public static OrderResponseDTO toDTO(Order order) {
        List<OrderItemDTO> items = order.getItems().stream()
                .map(OrderItemFactory::toDTO)
                .toList();

        return new OrderResponseDTO(
                order.getId(),
                items,
                order.getTotalAmount(),
                order.getStatus(),
                order.getCreatedDate()
        );
    }
}
