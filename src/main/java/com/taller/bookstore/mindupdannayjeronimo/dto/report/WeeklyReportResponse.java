package com.taller.bookstore.mindupdannayjeronimo.dto.report;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.RiskLevel;

import java.time.LocalDate;
import java.util.List;

public record WeeklyReportResponse(
        Long id,
        Long studentId,
        String studentName,
        LocalDate weekStart,
        LocalDate weekEnd,
        Integer averageScore,
        RiskLevel dominantRiskLevel,
        String summary,
        String recommendedPlan,
        List<String> recommendedResources
) {
}

