package com.taller.bookstore.mindupdannayjeronimo.controller;

import com.taller.bookstore.mindupdannayjeronimo.dto.assessment.AssessmentResponse;
import com.taller.bookstore.mindupdannayjeronimo.dto.assessment.CreateAssessmentRequest;
import com.taller.bookstore.mindupdannayjeronimo.service.AssessmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assessments")
public class AssessmentController {

    private final AssessmentService assessmentService;

    public AssessmentController(AssessmentService assessmentService) {
        this.assessmentService = assessmentService;
    }

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<AssessmentResponse> create(@Valid @RequestBody CreateAssessmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(assessmentService.createForCurrentStudent(request));
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public List<AssessmentResponse> getMine() {
        return assessmentService.getCurrentStudentAssessments();
    }

    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public List<AssessmentResponse> getByStudent(@PathVariable Long studentId) {
        return assessmentService.getByStudent(studentId);
    }
}

