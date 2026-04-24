package com.taller.bookstore.mindupdannayjeronimo.security;

import com.taller.bookstore.mindupdannayjeronimo.config.exception.BusinessException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {

    public String currentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new BusinessException("Authenticated user not found");
        }
        return authentication.getName();
    }
}

