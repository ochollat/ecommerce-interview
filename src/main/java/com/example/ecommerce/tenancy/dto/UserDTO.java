package com.example.ecommerce.tenancy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserDTO(
        @NotNull
        @NotBlank
        String name,

        @NotNull
        @NotBlank
        String email,

        String password
) {
}
