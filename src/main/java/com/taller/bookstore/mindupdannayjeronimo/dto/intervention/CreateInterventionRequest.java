package com.taller.bookstore.mindupdannayjeronimo.dto.intervention;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CreateInterventionRequest(
        @NotNull(message = "Student id is required")
        Long studentId,
        Long alertId,
        @NotBlank(message = "Type is required")
        String type,
        @NotBlank(message = "Notes are required")
        @Size(max = 700, message = "Notes are too long")
        String notes,
        @NotBlank(message = "Recommended action is required")
        @Size(max = 400, message = "Recommended action is too long")
        String recommendedAction,
        @Future(message = "Scheduled date must be in the future")
        LocalDateTime scheduledAt
) {
}

