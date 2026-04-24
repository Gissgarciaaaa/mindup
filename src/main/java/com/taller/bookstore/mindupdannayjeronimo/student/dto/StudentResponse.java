package com.taller.bookstore.mindupdannayjeronimo.student.dto;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;

public record StudentResponse(
        Long id,
        Long userId,
        String fullName,
        String email,
        String studentCode,
        String programName,
        Integer semester,
        String faculty,
        RiskLevel currentRiskLevel,
        Integer latestAiScore
) {
}
