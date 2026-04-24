package com.taller.bookstore.mindupdannayjeronimo.intervention;

import com.taller.bookstore.mindupdannayjeronimo.common.exception.ResourceNotFoundException;
import com.taller.bookstore.mindupdannayjeronimo.domain.enums.InterventionStatus;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.Alert;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.AppUser;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.Intervention;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.ProfessionalProfile;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.StudentProfile;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.AlertRepository;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.AppUserRepository;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.InterventionRepository;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.ProfessionalProfileRepository;
import com.taller.bookstore.mindupdannayjeronimo.intervention.dto.CreateInterventionRequest;
import com.taller.bookstore.mindupdannayjeronimo.intervention.dto.InterventionResponse;
import com.taller.bookstore.mindupdannayjeronimo.security.SecurityUtils;
import com.taller.bookstore.mindupdannayjeronimo.student.StudentService;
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
