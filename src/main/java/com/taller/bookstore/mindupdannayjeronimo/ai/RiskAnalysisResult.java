package com.taller.bookstore.mindupdannayjeronimo.ai;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;

import java.util.List;

public record RiskAnalysisResult(
        int score,
        RiskLevel riskLevel,
        String summary,
        List<String> recommendedActions,
        boolean createAlert
) {
}
