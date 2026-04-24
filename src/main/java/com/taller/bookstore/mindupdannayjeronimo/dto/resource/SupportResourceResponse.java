package com.taller.bookstore.mindupdannayjeronimo.dto.resource;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.ResourceCategory;
import com.taller.bookstore.mindupdannayjeronimo.entity.enums.RiskLevel;

public record SupportResourceResponse(
        Long id,
        String title,
        ResourceCategory category,
        String description,
        String url,
        RiskLevel minRiskLevel
) {
}

