package com.taller.bookstore.mindupdannayjeronimo.dto.intervention;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.InterventionStatus;

import java.time.LocalDateTime;

public record InterventionResponse(
        Long id,
        Long studentId,
        String studentName,
        String type,
        String notes,
        String recommendedAction,
        InterventionStatus status,
        String professionalName,
        Long alertId,
        LocalDateTime scheduledAt,
        LocalDateTime createdAt
) {
}

