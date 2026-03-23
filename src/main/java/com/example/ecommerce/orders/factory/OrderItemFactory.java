package com.example.ecommerce.orders.factory;

import com.example.ecommerce.orders.dto.OrderItemDTO;
import com.example.ecommerce.orders.entity.OrderItem;
import com.example.ecommerce.products.factory.ProductFactory;

import java.math.BigDecimal;

public class OrderItemFactory {
    public static OrderItemDTO toDTO(OrderItem orderItem) {
        return new OrderItemDTO(
                ProductFactory.toDTO(orderItem.getProduct()),
                orderItem.getQuantity(),
                orderItem.getUnitPrice(),
                orderItem.getUnitPrice().multiply(BigDecimal.valueOf(orderItem.getQuantity()))
        );
    }
}
