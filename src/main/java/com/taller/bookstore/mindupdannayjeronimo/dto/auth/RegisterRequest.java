package com.taller.bookstore.mindupdannayjeronimo.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Full name is required")
        @Size(max = 120, message = "Full name is too long")
        String fullName,
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required")
        String email,
        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must contain at least 8 characters")
        String password,
        @NotBlank(message = "Student code is required")
        String studentCode,
        @NotBlank(message = "Program name is required")
        String programName,
        @Min(value = 1, message = "Semester must be at least 1")
        @Max(value = 20, message = "Semester must be at most 20")
        Integer semester,
        @NotBlank(message = "Faculty is required")
        String faculty
) {
}

