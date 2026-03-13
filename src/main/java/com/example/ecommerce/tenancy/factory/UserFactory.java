package com.example.ecommerce.tenancy.factory;

import com.example.ecommerce.tenancy.dto.UserDTO;
import com.example.ecommerce.tenancy.entity.user.User;

public class UserFactory {
    public static User toEntity(UserDTO userDTO) {
        User user = new User();
        user.setEmail(userDTO.email());
        user.setPassword(userDTO.password());
        user.setName(userDTO.name());
        return user;
    }

    public static UserDTO toDTO(User user) {
        return new UserDTO(
                user.getName(),
                user.getEmail(),
                null
        );
    }
}
