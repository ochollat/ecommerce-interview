package com.example.ecommerce.tenancy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AuthRequest(
        @NotNull
        @NotBlank
        String username,

        @NotNull
        @NotBlank
        String password
) {
}
