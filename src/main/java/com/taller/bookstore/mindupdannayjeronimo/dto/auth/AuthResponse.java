package com.taller.bookstore.mindupdannayjeronimo.dto.auth;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.RoleName;

public record AuthResponse(
        String token,
        Long userId,
        String fullName,
        String email,
        RoleName role
) {
}

