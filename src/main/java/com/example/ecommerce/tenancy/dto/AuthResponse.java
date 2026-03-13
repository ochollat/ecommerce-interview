package com.example.ecommerce.tenancy.dto;

public record AuthResponse(
        String accessToken,
        String expiresIn,
        UserDTO userDTO
) {
}
