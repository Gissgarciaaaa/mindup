package com.taller.bookstore.mindupdannayjeronimo.auth.dto;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RoleName;

public record AuthResponse(
        String token,
        Long userId,
        String fullName,
        String email,
        RoleName role
) {
}
