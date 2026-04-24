package com.taller.bookstore.mindupdannayjeronimo.alert.dto;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.AlertStatus;
import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;

import java.time.LocalDateTime;

public record AlertResponse(
        Long id,
        Long studentId,
        String studentName,
        Long assessmentId,
        RiskLevel riskLevel,
        AlertStatus status,
        String message,
        LocalDateTime createdAt
) {
}
