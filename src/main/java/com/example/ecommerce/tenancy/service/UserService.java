package com.example.ecommerce.tenancy.service;

import com.example.ecommerce.tenancy.dto.AuthRequest;
import com.example.ecommerce.tenancy.dto.AuthResponse;
import com.example.ecommerce.tenancy.dto.UserDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {
    Page<UserDTO> findAll(Pageable pageable);

    UserDTO findLoggedInUser();

    UserDTO findByUuid(UUID uuid);

    UserDTO save(UserDTO user);

    AuthResponse login(AuthRequest authRequest);
}
