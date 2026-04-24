package com.taller.bookstore.mindupdannayjeronimo.domain.model;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "daily_assessments")
public class DailyAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate assessmentDate;

    @Column(nullable = false)
    private Integer stressLevel;

    @Column(nullable = false)
    private Integer anxietyLevel;

    @Column(nullable = false)
    private Integer moodLevel;

    @Column(nullable = false)
    private Integer sleepQuality;

    @Column(nullable = false)
    private Integer socialSupportLevel;

    @Column(length = 1200)
    private String notes;

    @Column(nullable = false)
    private Integer aiScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RiskLevel riskLevel;

    @Column(nullable = false, length = 800)
    private String aiSummary;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private StudentProfile student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "weekly_report_id")
    private WeeklyReport weeklyReport;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
