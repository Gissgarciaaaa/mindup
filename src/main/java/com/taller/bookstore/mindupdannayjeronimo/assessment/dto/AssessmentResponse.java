package com.taller.bookstore.mindupdannayjeronimo.assessment.dto;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;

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
