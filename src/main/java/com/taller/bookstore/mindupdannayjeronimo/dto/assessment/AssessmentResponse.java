package com.taller.bookstore.mindupdannayjeronimo.dto.assessment;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.RiskLevel;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record AssessmentResponse(
        Long id,
        Long studentId,
        String studentName,
        LocalDate assessmentDate,
        Integer stressLevel,
        Integer anxietyLevel,
        Integer moodLevel,
        Integer sleepQuality,
        Integer socialSupportLevel,
        String notes,
        Integer aiScore,
        RiskLevel riskLevel,
        String aiSummary,
        LocalDateTime createdAt
) {
}

