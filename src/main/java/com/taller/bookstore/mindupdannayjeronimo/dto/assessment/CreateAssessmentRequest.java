package com.taller.bookstore.mindupdannayjeronimo.dto.assessment;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateAssessmentRequest(
        LocalDate assessmentDate,
        @Min(value = 1, message = "Stress level must be between 1 and 5")
        @Max(value = 5, message = "Stress level must be between 1 and 5")
        Integer stressLevel,
        @Min(value = 1, message = "Anxiety level must be between 1 and 5")
        @Max(value = 5, message = "Anxiety level must be between 1 and 5")
        Integer anxietyLevel,
        @Min(value = 1, message = "Mood level must be between 1 and 5")
        @Max(value = 5, message = "Mood level must be between 1 and 5")
        Integer moodLevel,
        @Min(value = 1, message = "Sleep quality must be between 1 and 5")
        @Max(value = 5, message = "Sleep quality must be between 1 and 5")
        Integer sleepQuality,
        @Min(value = 1, message = "Social support level must be between 1 and 5")
        @Max(value = 5, message = "Social support level must be between 1 and 5")
        Integer socialSupportLevel,
        @NotBlank(message = "Notes are required")
        @Size(max = 1200, message = "Notes are too long")
        String notes
) {
}

