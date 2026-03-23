package com.example.ecommerce.tenancy.factory;

import com.example.ecommerce.tenancy.dto.UserDTO;
import com.example.ecommerce.tenancy.entity.user.User;

public class UserFactory {

    public static User toEntity(UserDTO dto) {
        User user = new User();
        user.setName(dto.name());
        user.setMobile(dto.mobile());
        user.setEmail(dto.email());
        user.setPasswordHash(dto.password());
        return user;
    }

    public static UserDTO toDTO(User user) {
        return new UserDTO(
                user.getName(),
                user.getMobile(),
                user.getEmail(),
                null
        );
    }
}