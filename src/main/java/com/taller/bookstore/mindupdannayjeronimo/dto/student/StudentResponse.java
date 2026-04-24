package com.taller.bookstore.mindupdannayjeronimo.dto.student;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.RiskLevel;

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

