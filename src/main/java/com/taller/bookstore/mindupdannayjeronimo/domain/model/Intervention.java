package com.taller.bookstore.mindupdannayjeronimo.domain.model;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.InterventionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "interventions")
public class Intervention {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String type;

    @Column(nullable = false, length = 700)
    private String notes;

    @Column(nullable = false, length = 400)
    private String recommendedAction;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private InterventionStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime scheduledAt;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private StudentProfile student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professional_id")
    private ProfessionalProfile professional;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "alert_id")
    private Alert alert;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
