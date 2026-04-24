package com.taller.bookstore.mindupdannayjeronimo.alert.dto;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.AlertStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateAlertStatusRequest(
        @NotNull(message = "Status is required")
        AlertStatus status
) {
}
