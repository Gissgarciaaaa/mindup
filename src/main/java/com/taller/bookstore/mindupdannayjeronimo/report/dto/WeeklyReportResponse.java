package com.taller.bookstore.mindupdannayjeronimo.report.dto;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;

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
