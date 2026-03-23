package com.example.ecommerce.common.service;

import com.example.ecommerce.tenancy.entity.user.User;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuthenticatedUserResolver {
    public Long getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth.getPrincipal() == null) {
            throw new AccessDeniedException("No authenticated user found");
        }

        Object principal = auth.getPrincipal();

        if (!(principal instanceof User user)) {
            throw new AccessDeniedException("Unexpected principal type: " + principal.getClass().getSimpleName());
        }

        return user.getId();
    }
}
