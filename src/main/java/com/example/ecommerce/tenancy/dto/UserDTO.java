package com.example.ecommerce.tenancy.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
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
