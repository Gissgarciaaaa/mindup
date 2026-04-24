package com.taller.bookstore.mindupdannayjeronimo.dto.alert;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.AlertStatus;
import com.taller.bookstore.mindupdannayjeronimo.entity.enums.RiskLevel;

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

