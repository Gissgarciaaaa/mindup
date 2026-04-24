package com.taller.bookstore.mindupdannayjeronimo.domain.model;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.AlertStatus;
import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "alerts")
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RiskLevel riskLevel;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AlertStatus status;

    @Column(nullable = false, length = 600)
    private String message;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private StudentProfile student;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "assessment_id", unique = true)
    private DailyAssessment assessment;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
