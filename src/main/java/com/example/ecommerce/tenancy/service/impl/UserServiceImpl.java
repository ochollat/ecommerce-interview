package com.example.ecommerce.tenancy.service.impl;

import com.example.ecommerce.common.exceptions.RecordNotFoundException;
import com.example.ecommerce.tenancy.dto.AuthRequest;
import com.example.ecommerce.tenancy.dto.AuthResponse;
import com.example.ecommerce.tenancy.dto.UserDTO;
import com.example.ecommerce.tenancy.entity.user.User;
import com.example.ecommerce.tenancy.factory.UserFactory;
import com.example.ecommerce.tenancy.repository.UserRepository;
import com.example.ecommerce.tenancy.security.services.JwtService;
import com.example.ecommerce.tenancy.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public Page<UserDTO> findAll(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(UserFactory::toDTO);
    }

    @Override
    public UserDTO findLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) {
            throw new AccessDeniedException("You are not allowed to access this resource");
        }

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RecordNotFoundException("User not found"));
        return UserFactory.toDTO(user);
    }

    @Override
    public UserDTO findByUuid(UUID uuid) {
        return userRepository.findByUuid(uuid).map(UserFactory::toDTO)
                .orElseThrow(() -> new RecordNotFoundException("User not found"));
    }

    @Override
    public UserDTO save(UserDTO user) {
        User userEntity = UserFactory.toEntity(user);
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        userEntity = userRepository.save(userEntity);
        return UserFactory.toDTO(userEntity);
    }

    @Override
    public AuthResponse login(AuthRequest authRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.username(),
                        authRequest.password()
                )
        );

        User user = userRepository.findByEmail(authRequest.username())
                .orElseThrow(() -> new RecordNotFoundException("User not found"));

        String token = jwtService.generateToken(user);

        return new AuthResponse(token, jwtService.extractExpiration(token).toString(), UserFactory.toDTO(user));
    }
}
