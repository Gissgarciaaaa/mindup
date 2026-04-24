package com.taller.bookstore.mindupdannayjeronimo.controller;

import com.taller.bookstore.mindupdannayjeronimo.dto.intervention.CreateInterventionRequest;
import com.taller.bookstore.mindupdannayjeronimo.dto.intervention.InterventionResponse;
import com.taller.bookstore.mindupdannayjeronimo.service.InterventionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interventions")
public class InterventionController {

    private final InterventionService interventionService;

    public InterventionController(InterventionService interventionService) {
        this.interventionService = interventionService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public ResponseEntity<InterventionResponse> create(@Valid @RequestBody CreateInterventionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(interventionService.create(request));
    }

    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public List<InterventionResponse> getByStudent(@PathVariable Long studentId) {
        return interventionService.getByStudent(studentId);
    }
}

