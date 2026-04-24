package com.taller.bookstore.mindupdannayjeronimo.controller;

import com.taller.bookstore.mindupdannayjeronimo.dto.student.StudentResponse;
import com.taller.bookstore.mindupdannayjeronimo.service.StudentService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public StudentResponse getMe() {
        return studentService.getCurrentStudent();
    }

    @GetMapping("/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public StudentResponse getById(@PathVariable Long studentId) {
        return studentService.getById(studentId);
    }

    @GetMapping("/prioritized")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSIONAL')")
    public List<StudentResponse> getPrioritizedStudents() {
        return studentService.findPrioritizedStudents();
    }
}

