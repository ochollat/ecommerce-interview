package com.example.ecommerce.tenancy.controller;

import com.example.ecommerce.common.dto.ApiResponse;
import com.example.ecommerce.tenancy.dto.UserDTO;
import com.example.ecommerce.tenancy.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @ResponseStatus(HttpStatus.OK)
    @PostMapping("/login")
    public ApiResponse<Void> login() {

        return ApiResponse.success(null, "Login successful");
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public ApiResponse<UserDTO> register(@Valid @RequestBody UserDTO userDTO) {
        UserDTO user = userService.save(userDTO);
        return ApiResponse.success(user, "Registration successful");
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/me")
    public ApiResponse<UserDTO> me() {
        UserDTO currentUser = userService.findLoggedInUser();
        return ApiResponse.success(currentUser, "User details");
    }

}
