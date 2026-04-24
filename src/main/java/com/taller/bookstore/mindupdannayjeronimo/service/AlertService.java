package com.taller.bookstore.mindupdannayjeronimo.service;

import com.taller.bookstore.mindupdannayjeronimo.dto.alert.AlertResponse;
import com.taller.bookstore.mindupdannayjeronimo.config.exception.ResourceNotFoundException;
import com.taller.bookstore.mindupdannayjeronimo.entity.enums.AlertStatus;
import com.taller.bookstore.mindupdannayjeronimo.entity.Alert;
import com.taller.bookstore.mindupdannayjeronimo.entity.DailyAssessment;
import com.taller.bookstore.mindupdannayjeronimo.repository.AlertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AlertService {

    private final AlertRepository alertRepository;

    public AlertService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    @Transactional
    public void createAlert(DailyAssessment assessment) {
        Alert alert = new Alert();
        alert.setAssessment(assessment);
        alert.setStudent(assessment.getStudent());
        alert.setRiskLevel(assessment.getRiskLevel());
        alert.setStatus(AlertStatus.OPEN);
        alert.setMessage("El sistema detecto un caso con riesgo %s y requiere seguimiento prioritario.".formatted(assessment.getRiskLevel()));
        alertRepository.save(alert);
    }

    public List<AlertResponse> findAll() {
        return alertRepository.findAllByOrderByCreatedAtDesc().stream().map(this::toResponse).toList();
    }

    public List<AlertResponse> findByStudent(Long studentId) {
        return alertRepository.findByStudentIdOrderByCreatedAtDesc(studentId).stream().map(this::toResponse).toList();
    }

    @Transactional
    public AlertResponse updateStatus(Long alertId, AlertStatus status) {
        Alert alert = alertRepository.findById(alertId)
                .orElseThrow(() -> new ResourceNotFoundException("Alert not found"));
        alert.setStatus(status);
        return toResponse(alert);
    }

    private AlertResponse toResponse(Alert alert) {
        return new AlertResponse(
                alert.getId(),
                alert.getStudent().getId(),
                alert.getStudent().getUser().getFullName(),
                alert.getAssessment().getId(),
                alert.getRiskLevel(),
                alert.getStatus(),
                alert.getMessage(),
                alert.getCreatedAt()
        );
    }
}


