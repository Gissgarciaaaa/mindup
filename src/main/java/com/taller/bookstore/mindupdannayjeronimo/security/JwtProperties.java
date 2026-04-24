package com.taller.bookstore.mindupdannayjeronimo.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.security")
public record JwtProperties(String jwtSecret, long jwtExpirationMinutes) {
}

