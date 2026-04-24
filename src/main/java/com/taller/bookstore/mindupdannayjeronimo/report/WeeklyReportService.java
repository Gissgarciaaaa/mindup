package com.taller.bookstore.mindupdannayjeronimo.report;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.DailyAssessment;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.StudentProfile;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.WeeklyReport;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.DailyAssessmentRepository;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.WeeklyReportRepository;
import com.taller.bookstore.mindupdannayjeronimo.report.dto.WeeklyReportResponse;
import com.taller.bookstore.mindupdannayjeronimo.resource.SupportResourceService;
import com.taller.bookstore.mindupdannayjeronimo.resource.dto.SupportResourceResponse;
import com.taller.bookstore.mindupdannayjeronimo.student.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
public class WeeklyReportService {

    private final WeeklyReportRepository weeklyReportRepository;
    private final DailyAssessmentRepository dailyAssessmentRepository;
    private final StudentService studentService;
    private final SupportResourceService supportResourceService;

    public WeeklyReportService(
            WeeklyReportRepository weeklyReportRepository,
            DailyAssessmentRepository dailyAssessmentRepository,
            StudentService studentService,
            SupportResourceService supportResourceService
    ) {
        this.weeklyReportRepository = weeklyReportRepository;
        this.dailyAssessmentRepository = dailyAssessmentRepository;
        this.studentService = studentService;
        this.supportResourceService = supportResourceService;
    }

    @Transactional
    public WeeklyReportResponse generate(Long studentId, LocalDate referenceDate) {
        StudentProfile student = studentService.findEntityById(studentId);
        LocalDate weekStart = referenceDate.with(DayOfWeek.MONDAY);
        LocalDate weekEnd = referenceDate.with(DayOfWeek.SUNDAY);

        List<DailyAssessment> assessments = dailyAssessmentRepository
                .findByStudentIdAndAssessmentDateBetweenOrderByAssessmentDateAsc(studentId, weekStart, weekEnd);

        int averageScore = assessments.isEmpty() ? 0 : (int) Math.round(
                assessments.stream().mapToInt(DailyAssessment::getAiScore).average().orElse(0)
        );

        RiskLevel dominantRisk = assessments.stream()
                .map(DailyAssessment::getRiskLevel)
                .max(Comparator.comparingInt(Enum::ordinal))
                .orElse(RiskLevel.LOW);

        WeeklyReport report = weeklyReportRepository.findByStudentIdAndWeekStartAndWeekEnd(studentId, weekStart, weekEnd)
                .orElseGet(WeeklyReport::new);

        report.setStudent(student);
        report.setWeekStart(weekStart);
        report.setWeekEnd(weekEnd);
        report.setAverageScore(averageScore);
        report.setDominantRiskLevel(dominantRisk);
        report.setSummary(buildSummary(assessments.size(), averageScore, dominantRisk));
        report.setRecommendedPlan(buildPlan(dominantRisk));

        WeeklyReport saved = weeklyReportRepository.save(report);
        assessments.forEach(assessment -> assessment.setWeeklyReport(saved));

        List<String> resources = supportResourceService.getRecommendationsByStudent(studentId).stream()
                .map(SupportResourceResponse::title)
                .toList();

        return new WeeklyReportResponse(
                saved.getId(),
                student.getId(),
                student.getUser().getFullName(),
                saved.getWeekStart(),
                saved.getWeekEnd(),
                saved.getAverageScore(),
                saved.getDominantRiskLevel(),
                saved.getSummary(),
                saved.getRecommendedPlan(),
                resources
        );
    }

    private String buildSummary(int assessmentsCount, int averageScore, RiskLevel riskLevel) {
        return "Se analizaron %d evaluaciones en la semana. El puntaje promedio fue %d y el riesgo dominante fue %s."
                .formatted(assessmentsCount, averageScore, riskLevel);
    }

    private String buildPlan(RiskLevel riskLevel) {
        return switch (riskLevel) {
            case LOW -> "Continuar seguimiento con autocuidado, pausas activas y habitos saludables.";
            case MEDIUM -> "Reforzar manejo del estres, acompanamiento preventivo y monitoreo semanal.";
            case HIGH -> "Priorizar seguimiento profesional, activar recursos intensivos y revisar alertas abiertas.";
            case CRITICAL -> "Aplicar protocolo institucional inmediato con acompanamiento profesional prioritario.";
        };
    }
}
