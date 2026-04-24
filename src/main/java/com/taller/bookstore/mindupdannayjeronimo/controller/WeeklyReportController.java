package com.taller.bookstore.mindupdannayjeronimo.controller;

import com.taller.bookstore.mindupdannayjeronimo.dto.report.WeeklyReportResponse;
import com.taller.bookstore.mindupdannayjeronimo.service.WeeklyReportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/reports")
public class WeeklyReportController {

    private final WeeklyReportService weeklyReportService;

    public WeeklyReportController(WeeklyReportService weeklyReportService) {
        this.weeklyReportService = weeklyReportService;
    }

    @PostMapping("/students/{studentId}/weekly")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public WeeklyReportResponse generateWeeklyReport(
            @PathVariable Long studentId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate referenceDate
    ) {
        return weeklyReportService.generate(studentId, referenceDate != null ? referenceDate : LocalDate.now());
    }
}

