package com.taller.bookstore.mindupdannayjeronimo.service;

import com.taller.bookstore.mindupdannayjeronimo.dto.ai.RiskAnalysisResult;
import com.taller.bookstore.mindupdannayjeronimo.service.ai.RiskAnalysisService;
import com.taller.bookstore.mindupdannayjeronimo.dto.assessment.AssessmentResponse;
import com.taller.bookstore.mindupdannayjeronimo.dto.assessment.CreateAssessmentRequest;
import com.taller.bookstore.mindupdannayjeronimo.config.exception.BusinessException;
import com.taller.bookstore.mindupdannayjeronimo.config.exception.ResourceNotFoundException;
import com.taller.bookstore.mindupdannayjeronimo.entity.DailyAssessment;
import com.taller.bookstore.mindupdannayjeronimo.entity.StudentProfile;
import com.taller.bookstore.mindupdannayjeronimo.repository.DailyAssessmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class AssessmentService {

    private final DailyAssessmentRepository dailyAssessmentRepository;
    private final StudentService studentService;
    private final RiskAnalysisService riskAnalysisService;
    private final AlertService alertService;

    public AssessmentService(
            DailyAssessmentRepository dailyAssessmentRepository,
            StudentService studentService,
            RiskAnalysisService riskAnalysisService,
            AlertService alertService
    ) {
        this.dailyAssessmentRepository = dailyAssessmentRepository;
        this.studentService = studentService;
        this.riskAnalysisService = riskAnalysisService;
        this.alertService = alertService;
    }

    @Transactional
    public AssessmentResponse createForCurrentStudent(CreateAssessmentRequest request) {
        StudentProfile student = studentService.findCurrentStudentEntity();
        LocalDate assessmentDate = request.assessmentDate() != null ? request.assessmentDate() : LocalDate.now();

        if (dailyAssessmentRepository.existsByStudentIdAndAssessmentDate(student.getId(), assessmentDate)) {
            throw new BusinessException("An assessment already exists for the selected date");
        }

        RiskAnalysisResult result = riskAnalysisService.analyze(request);

        DailyAssessment assessment = new DailyAssessment();
        assessment.setStudent(student);
        assessment.setAssessmentDate(assessmentDate);
        assessment.setStressLevel(request.stressLevel());
        assessment.setAnxietyLevel(request.anxietyLevel());
        assessment.setMoodLevel(request.moodLevel());
        assessment.setSleepQuality(request.sleepQuality());
        assessment.setSocialSupportLevel(request.socialSupportLevel());
        assessment.setNotes(request.notes());
        assessment.setAiScore(result.score());
        assessment.setRiskLevel(result.riskLevel());
        assessment.setAiSummary(result.summary());

        DailyAssessment saved = dailyAssessmentRepository.save(assessment);
        if (result.createAlert()) {
            alertService.createAlert(saved);
        }

        return toResponse(saved);
    }

    public List<AssessmentResponse> getCurrentStudentAssessments() {
        StudentProfile student = studentService.findCurrentStudentEntity();
        return dailyAssessmentRepository.findByStudentIdOrderByAssessmentDateDescCreatedAtDesc(student.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<AssessmentResponse> getByStudent(Long studentId) {
        studentService.findEntityById(studentId);
        return dailyAssessmentRepository.findByStudentIdOrderByAssessmentDateDescCreatedAtDesc(studentId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DailyAssessment findLatestByStudent(Long studentId) {
        return dailyAssessmentRepository.findTopByStudentIdOrderByAssessmentDateDescCreatedAtDesc(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("No assessments found for student"));
    }

    AssessmentResponse toResponse(DailyAssessment assessment) {
        return new AssessmentResponse(
                assessment.getId(),
                assessment.getStudent().getId(),
                assessment.getStudent().getUser().getFullName(),
                assessment.getAssessmentDate(),
                assessment.getStressLevel(),
                assessment.getAnxietyLevel(),
                assessment.getMoodLevel(),
                assessment.getSleepQuality(),
                assessment.getSocialSupportLevel(),
                assessment.getNotes(),
                assessment.getAiScore(),
                assessment.getRiskLevel(),
                assessment.getAiSummary(),
                assessment.getCreatedAt()
        );
    }
}


