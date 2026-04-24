package com.taller.bookstore.mindupdannayjeronimo.dto.ai;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.RiskLevel;

import java.util.List;

public record RiskAnalysisResult(
        int score,
        RiskLevel riskLevel,
        String summary,
        List<String> recommendedActions,
        boolean createAlert
) {
}

