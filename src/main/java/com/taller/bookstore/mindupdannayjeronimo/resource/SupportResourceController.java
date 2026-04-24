package com.taller.bookstore.mindupdannayjeronimo.resource;

import com.taller.bookstore.mindupdannayjeronimo.resource.dto.SupportResourceResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class SupportResourceController {

    private final SupportResourceService supportResourceService;

    public SupportResourceController(SupportResourceService supportResourceService) {
        this.supportResourceService = supportResourceService;
    }

    @GetMapping("/public")
    public List<SupportResourceResponse> getPublicResources() {
        return supportResourceService.getPublicResources();
    }

    @GetMapping("/recommendations/me")
    @PreAuthorize("hasRole('STUDENT')")
    public List<SupportResourceResponse> getRecommendationsForCurrentStudent() {
        return supportResourceService.getRecommendationsForCurrentStudent();
    }

    @GetMapping("/recommendations/student/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public List<SupportResourceResponse> getRecommendationsByStudent(@PathVariable Long studentId) {
        return supportResourceService.getRecommendationsByStudent(studentId);
    }
}
