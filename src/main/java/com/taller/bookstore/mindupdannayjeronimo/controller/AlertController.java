package com.taller.bookstore.mindupdannayjeronimo.controller;

import com.taller.bookstore.mindupdannayjeronimo.dto.alert.AlertResponse;
import com.taller.bookstore.mindupdannayjeronimo.dto.alert.UpdateAlertStatusRequest;
import com.taller.bookstore.mindupdannayjeronimo.service.AlertService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public List<AlertResponse> getAll() {
        return alertService.findAll();
    }

    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public List<AlertResponse> getByStudent(@PathVariable Long studentId) {
        return alertService.findByStudent(studentId);
    }

    @PatchMapping("/{alertId}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public AlertResponse updateStatus(@PathVariable Long alertId, @Valid @RequestBody UpdateAlertStatusRequest request) {
        return alertService.updateStatus(alertId, request.status());
    }
}

