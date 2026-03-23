package com.example.ecommerce.tenancy.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserDTO(
        @NotBlank
        String name,

        @NotBlank
        String mobile,

        @NotBlank
        @Email
        String email,

        String password
) {
}