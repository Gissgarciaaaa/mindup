package com.taller.bookstore.mindupdannayjeronimo.service.ai;

import com.taller.bookstore.mindupdannayjeronimo.dto.ai.RiskAnalysisResult;
import com.taller.bookstore.mindupdannayjeronimo.dto.assessment.CreateAssessmentRequest;
import com.taller.bookstore.mindupdannayjeronimo.entity.enums.RiskLevel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class RiskAnalysisService {

    public RiskAnalysisResult analyze(CreateAssessmentRequest request) {
        int score = baseScore(request);
        String normalizedNotes = request.notes().toLowerCase(Locale.ROOT);

        if (containsAny(normalizedNotes, "insomnio", "agotado", "agotada", "sin energia", "cansancio")) {
            score += 8;
        }
        if (containsAny(normalizedNotes, "solo", "sola", "aislado", "aislada", "sin apoyo")) {
            score += 10;
        }
        if (containsAny(normalizedNotes, "ansiedad", "panico", "llanto", "estresado", "estresada")) {
            score += 12;
        }
        if (containsAny(normalizedNotes, "no puedo", "colapso", "crisis", "desbordado", "desbordada")) {
            score += 15;
        }

        score = Math.min(score, 100);
        RiskLevel riskLevel = resolveRiskLevel(score);
        List<String> actions = recommendedActions(riskLevel);
        String summary = buildSummary(request, riskLevel, score);

        return new RiskAnalysisResult(score, riskLevel, summary, actions, riskLevel == RiskLevel.HIGH || riskLevel == RiskLevel.CRITICAL);
    }

    private int baseScore(CreateAssessmentRequest request) {
        int stress = request.stressLevel() * 9;
        int anxiety = request.anxietyLevel() * 9;
        int mood = (6 - request.moodLevel()) * 8;
        int sleep = (6 - request.sleepQuality()) * 7;
        int support = (6 - request.socialSupportLevel()) * 7;
        return stress + anxiety + mood + sleep + support;
    }

    private RiskLevel resolveRiskLevel(int score) {
        if (score >= 80) {
            return RiskLevel.CRITICAL;
        }
        if (score >= 60) {
            return RiskLevel.HIGH;
        }
        if (score >= 35) {
            return RiskLevel.MEDIUM;
        }
        return RiskLevel.LOW;
    }

    private List<String> recommendedActions(RiskLevel riskLevel) {
        List<String> actions = new ArrayList<>();
        switch (riskLevel) {
            case LOW -> {
                actions.add("Mantener seguimiento diario y habitos de autocuidado.");
                actions.add("Reforzar pausas activas y tecnica breve de respiracion.");
            }
            case MEDIUM -> {
                actions.add("Sugerir seguimiento semanal con bienestar universitario.");
                actions.add("Asignar recursos de meditacion y manejo de estres.");
            }
            case HIGH -> {
                actions.add("Abrir alerta preventiva y priorizar revision profesional.");
                actions.add("Agendar orientacion dentro de las proximas 24 horas.");
            }
            case CRITICAL -> {
                actions.add("Escalar el caso de inmediato a profesional responsable.");
                actions.add("Activar protocolo institucional de acompanamiento prioritario.");
            }
        }
        return actions;
    }

    private String buildSummary(CreateAssessmentRequest request, RiskLevel riskLevel, int score) {
        return "AI clasifico el caso como %s con puntaje %d. Estres %d/5, ansiedad %d/5, estado de animo %d/5, sueno %d/5 y apoyo social %d/5."
                .formatted(
                        riskLevel,
                        score,
                        request.stressLevel(),
                        request.anxietyLevel(),
                        request.moodLevel(),
                        request.sleepQuality(),
                        request.socialSupportLevel()
                );
    }

    private boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }
}

