package com.taller.bookstore.mindupdannayjeronimo.resource;

import com.taller.bookstore.mindupdannayjeronimo.assessment.AssessmentService;
import com.taller.bookstore.mindupdannayjeronimo.common.exception.ResourceNotFoundException;
import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.DailyAssessment;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.SupportResource;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.SupportResourceRepository;
import com.taller.bookstore.mindupdannayjeronimo.resource.dto.SupportResourceResponse;
import com.taller.bookstore.mindupdannayjeronimo.student.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupportResourceService {

    private final SupportResourceRepository supportResourceRepository;
    private final StudentService studentService;
    private final AssessmentService assessmentService;

    public SupportResourceService(
            SupportResourceRepository supportResourceRepository,
            StudentService studentService,
            AssessmentService assessmentService
    ) {
        this.supportResourceRepository = supportResourceRepository;
        this.studentService = studentService;
        this.assessmentService = assessmentService;
    }

    public List<SupportResourceResponse> getPublicResources() {
        return supportResourceRepository.findByActiveTrueOrderByIdAsc().stream().map(this::toResponse).toList();
    }

    public List<SupportResourceResponse> getRecommendationsForCurrentStudent() {
        Long studentId = studentService.findCurrentStudentEntity().getId();
        return getRecommendationsByStudent(studentId);
    }

    public List<SupportResourceResponse> getRecommendationsByStudent(Long studentId) {
        studentService.findEntityById(studentId);
        DailyAssessment latestAssessment = assessmentService.findLatestByStudent(studentId);
        RiskLevel riskLevel = latestAssessment.getRiskLevel();

        List<SupportResourceResponse> recommendations = supportResourceRepository.findByActiveTrueOrderByIdAsc().stream()
                .filter(resource -> isApplicable(resource.getMinRiskLevel(), riskLevel))
                .map(this::toResponse)
                .limit(4)
                .toList();

        if (recommendations.isEmpty()) {
            throw new ResourceNotFoundException("No support resources found for current risk level");
        }
        return recommendations;
    }

    private boolean isApplicable(RiskLevel minimumLevel, RiskLevel actualLevel) {
        return actualLevel.ordinal() >= minimumLevel.ordinal();
    }

    private SupportResourceResponse toResponse(SupportResource resource) {
        return new SupportResourceResponse(
                resource.getId(),
                resource.getTitle(),
                resource.getCategory(),
                resource.getDescription(),
                resource.getUrl(),
                resource.getMinRiskLevel()
        );
    }
}
