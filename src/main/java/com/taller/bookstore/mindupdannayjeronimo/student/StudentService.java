package com.taller.bookstore.mindupdannayjeronimo.student;

import com.taller.bookstore.mindupdannayjeronimo.common.exception.ResourceNotFoundException;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.AppUser;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.DailyAssessment;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.StudentProfile;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.AppUserRepository;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.DailyAssessmentRepository;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.StudentProfileRepository;
import com.taller.bookstore.mindupdannayjeronimo.security.SecurityUtils;
import com.taller.bookstore.mindupdannayjeronimo.student.dto.StudentResponse;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class StudentService {

    private final StudentProfileRepository studentProfileRepository;
    private final DailyAssessmentRepository dailyAssessmentRepository;
    private final AppUserRepository appUserRepository;
    private final SecurityUtils securityUtils;

    public StudentService(
            StudentProfileRepository studentProfileRepository,
            DailyAssessmentRepository dailyAssessmentRepository,
            AppUserRepository appUserRepository,
            SecurityUtils securityUtils
    ) {
        this.studentProfileRepository = studentProfileRepository;
        this.dailyAssessmentRepository = dailyAssessmentRepository;
        this.appUserRepository = appUserRepository;
        this.securityUtils = securityUtils;
    }

    public StudentProfile findEntityById(Long studentId) {
        return studentProfileRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
    }

    public StudentProfile findCurrentStudentEntity() {
        AppUser user = appUserRepository.findByEmail(securityUtils.currentUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
        return studentProfileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found"));
    }

    public StudentResponse getCurrentStudent() {
        return toResponse(findCurrentStudentEntity());
    }

    public StudentResponse getById(Long studentId) {
        return toResponse(findEntityById(studentId));
    }

    public List<StudentResponse> findPrioritizedStudents() {
        return studentProfileRepository.findAll().stream()
                .map(this::toResponse)
                .sorted(Comparator.comparing(StudentResponse::latestAiScore, Comparator.nullsLast(Comparator.reverseOrder()))
                        .thenComparing(StudentResponse::fullName))
                .toList();
    }

    private StudentResponse toResponse(StudentProfile profile) {
        DailyAssessment latestAssessment = dailyAssessmentRepository.findTopByStudentIdOrderByAssessmentDateDescCreatedAtDesc(profile.getId())
                .orElse(null);

        return new StudentResponse(
                profile.getId(),
                profile.getUser().getId(),
                profile.getUser().getFullName(),
                profile.getUser().getEmail(),
                profile.getStudentCode(),
                profile.getProgramName(),
                profile.getSemester(),
                profile.getFaculty(),
                latestAssessment != null ? latestAssessment.getRiskLevel() : null,
                latestAssessment != null ? latestAssessment.getAiScore() : null
        );
    }
}
