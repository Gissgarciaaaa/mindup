package com.taller.bookstore.mindupdannayjeronimo.dto.alert;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.AlertStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateAlertStatusRequest(
        @NotNull(message = "Status is required")
        AlertStatus status
) {
}

