package com.example.ecommerce.orders.controller;

import com.example.ecommerce.common.dto.ApiResponse;
import com.example.ecommerce.orders.dto.OrderResponseDTO;
import com.example.ecommerce.orders.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/checkout")
    public ApiResponse<OrderResponseDTO> checkout() {
        return ApiResponse.success(orderService.checkout(), "Order placed successfully");
    }

    @GetMapping
    public ApiResponse<List<OrderResponseDTO>> getOrderHistory(Pageable pageable) {
        return ApiResponse.paged(orderService.getOrderHistory(pageable), "Orders retrieved successfully");
    }

    @GetMapping("/{orderId}")
    public ApiResponse<OrderResponseDTO> getOrder(@PathVariable Long orderId) {
        return ApiResponse.success(orderService.findOrderById(orderId), "Order retrieved successfully");
    }
}
