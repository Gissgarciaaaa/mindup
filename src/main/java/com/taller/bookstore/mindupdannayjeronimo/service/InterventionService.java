package com.taller.bookstore.mindupdannayjeronimo.service;

import com.taller.bookstore.mindupdannayjeronimo.config.exception.ResourceNotFoundException;
import com.taller.bookstore.mindupdannayjeronimo.entity.enums.InterventionStatus;
import com.taller.bookstore.mindupdannayjeronimo.entity.Alert;
import com.taller.bookstore.mindupdannayjeronimo.entity.AppUser;
import com.taller.bookstore.mindupdannayjeronimo.entity.Intervention;
import com.taller.bookstore.mindupdannayjeronimo.entity.ProfessionalProfile;
import com.taller.bookstore.mindupdannayjeronimo.entity.StudentProfile;
import com.taller.bookstore.mindupdannayjeronimo.repository.AlertRepository;
import com.taller.bookstore.mindupdannayjeronimo.repository.AppUserRepository;
import com.taller.bookstore.mindupdannayjeronimo.repository.InterventionRepository;
import com.taller.bookstore.mindupdannayjeronimo.repository.ProfessionalProfileRepository;
import com.taller.bookstore.mindupdannayjeronimo.dto.intervention.CreateInterventionRequest;
import com.taller.bookstore.mindupdannayjeronimo.dto.intervention.InterventionResponse;
import com.taller.bookstore.mindupdannayjeronimo.security.SecurityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InterventionService {

    private final InterventionRepository interventionRepository;
    private final StudentService studentService;
    private final AlertRepository alertRepository;
    private final AppUserRepository appUserRepository;
    private final ProfessionalProfileRepository professionalProfileRepository;
    private final SecurityUtils securityUtils;

    public InterventionService(
            InterventionRepository interventionRepository,
            StudentService studentService,
            AlertRepository alertRepository,
            AppUserRepository appUserRepository,
            ProfessionalProfileRepository professionalProfileRepository,
            SecurityUtils securityUtils
    ) {
        this.interventionRepository = interventionRepository;
        this.studentService = studentService;
        this.alertRepository = alertRepository;
        this.appUserRepository = appUserRepository;
        this.professionalProfileRepository = professionalProfileRepository;
        this.securityUtils = securityUtils;
    }

    @Transactional
    public InterventionResponse create(CreateInterventionRequest request) {
        StudentProfile student = studentService.findEntityById(request.studentId());
        ProfessionalProfile professional = resolveCurrentProfessional();
        Alert alert = request.alertId() == null ? null : alertRepository.findById(request.alertId())
                .orElseThrow(() -> new ResourceNotFoundException("Alert not found"));

        Intervention intervention = new Intervention();
        intervention.setStudent(student);
        intervention.setProfessional(professional);
        intervention.setAlert(alert);
        intervention.setType(request.type());
        intervention.setNotes(request.notes());
        intervention.setRecommendedAction(request.recommendedAction());
        intervention.setScheduledAt(request.scheduledAt());
        intervention.setStatus(InterventionStatus.PENDING);

        return toResponse(interventionRepository.save(intervention));
    }

    public List<InterventionResponse> getByStudent(Long studentId) {
        studentService.findEntityById(studentId);
        return interventionRepository.findByStudentIdOrderByCreatedAtDesc(studentId).stream()
                .map(this::toResponse)
                .toList();
    }

    private ProfessionalProfile resolveCurrentProfessional() {
        AppUser user = appUserRepository.findByEmail(securityUtils.currentUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
        return professionalProfileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Professional profile not found"));
    }

    private InterventionResponse toResponse(Intervention intervention) {
        return new InterventionResponse(
                intervention.getId(),
                intervention.getStudent().getId(),
                intervention.getStudent().getUser().getFullName(),
                intervention.getType(),
                intervention.getNotes(),
                intervention.getRecommendedAction(),
                intervention.getStatus(),
                intervention.getProfessional() != null ? intervention.getProfessional().getUser().getFullName() : null,
                intervention.getAlert() != null ? intervention.getAlert().getId() : null,
                intervention.getScheduledAt(),
                intervention.getCreatedAt()
        );
    }
}


