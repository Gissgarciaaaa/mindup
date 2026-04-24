package com.taller.bookstore.mindupdannayjeronimo.resource.dto;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.ResourceCategory;
import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;

public record SupportResourceResponse(
        Long id,
        String title,
        ResourceCategory category,
        String description,
        String url,
        RiskLevel minRiskLevel
) {
}
