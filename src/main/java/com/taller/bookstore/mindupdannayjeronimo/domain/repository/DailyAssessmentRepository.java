package com.taller.bookstore.mindupdannayjeronimo.domain.repository;

import com.taller.bookstore.mindupdannayjeronimo.domain.model.DailyAssessment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DailyAssessmentRepository extends JpaRepository<DailyAssessment, Long> {

    Optional<DailyAssessment> findTopByStudentIdOrderByAssessmentDateDescCreatedAtDesc(Long studentId);

    List<DailyAssessment> findByStudentIdOrderByAssessmentDateDescCreatedAtDesc(Long studentId);

    List<DailyAssessment> findByStudentIdAndAssessmentDateBetweenOrderByAssessmentDateAsc(Long studentId, LocalDate start, LocalDate end);

    boolean existsByStudentIdAndAssessmentDate(Long studentId, LocalDate assessmentDate);
}
