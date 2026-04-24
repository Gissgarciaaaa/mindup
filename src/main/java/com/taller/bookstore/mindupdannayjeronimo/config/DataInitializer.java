package com.taller.bookstore.mindupdannayjeronimo.config;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.ResourceCategory;
import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RiskLevel;
import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RoleName;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.*;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadData(
            RoleRepository roleRepository,
            AppUserRepository appUserRepository,
            StudentProfileRepository studentProfileRepository,
            ProfessionalProfileRepository professionalProfileRepository,
            DailyAssessmentRepository dailyAssessmentRepository,
            SupportResourceRepository supportResourceRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            Role adminRole = roleRepository.save(new Role(RoleName.ADMIN));
            Role studentRole = roleRepository.save(new Role(RoleName.STUDENT));
            Role professionalRole = roleRepository.save(new Role(RoleName.PROFESSIONAL));

            AppUser admin = new AppUser();
            admin.setFullName("Coordinacion MindUp");
            admin.setEmail("admin@mindup.edu");
            admin.setPassword(passwordEncoder.encode("Admin123*"));
            admin.setRole(adminRole);
            appUserRepository.save(admin);

            AppUser professionalUser = new AppUser();
            professionalUser.setFullName("Laura Mendoza");
            professionalUser.setEmail("profesional@mindup.edu");
            professionalUser.setPassword(passwordEncoder.encode("Profesional123*"));
            professionalUser.setRole(professionalRole);
            AppUser savedProfessional = appUserRepository.save(professionalUser);

            ProfessionalProfile professionalProfile = new ProfessionalProfile();
            professionalProfile.setSpecialty("Psicologia clinica");
            professionalProfile.setLicenseCode("COL-PSI-2044");
            professionalProfile.setUser(savedProfessional);
            professionalProfileRepository.save(professionalProfile);

            AppUser studentUser = new AppUser();
            studentUser.setFullName("Daniela Aguilar");
            studentUser.setEmail("estudiante@mindup.edu");
            studentUser.setPassword(passwordEncoder.encode("Estudiante123*"));
            studentUser.setRole(studentRole);
            AppUser savedStudentUser = appUserRepository.save(studentUser);

            StudentProfile student = new StudentProfile();
            student.setStudentCode("USTA2026001");
            student.setProgramName("Ingenieria de Sistemas");
            student.setSemester(4);
            student.setFaculty("Ingenieria");
            student.setUser(savedStudentUser);
            StudentProfile savedStudent = studentProfileRepository.save(student);

            DailyAssessment assessment = new DailyAssessment();
            assessment.setStudent(savedStudent);
            assessment.setAssessmentDate(LocalDate.now().minusDays(1));
            assessment.setStressLevel(4);
            assessment.setAnxietyLevel(4);
            assessment.setMoodLevel(2);
            assessment.setSleepQuality(2);
            assessment.setSocialSupportLevel(3);
            assessment.setNotes("Me senti agotada y con mucha ansiedad por las entregas.");
            assessment.setAiScore(68);
            assessment.setRiskLevel(RiskLevel.HIGH);
            assessment.setAiSummary("Caso semilla con riesgo HIGH para mostrar priorizacion y seguimiento.");
            dailyAssessmentRepository.save(assessment);

            SupportResource meditation = new SupportResource();
            meditation.setTitle("Meditacion guiada de 10 minutos");
            meditation.setCategory(ResourceCategory.MEDITATION);
            meditation.setDescription("Rutina breve para regular ansiedad y mejorar enfoque.");
            meditation.setUrl("https://mindup.local/resources/meditacion-guiada");
            meditation.setMinRiskLevel(RiskLevel.LOW);

            SupportResource breathing = new SupportResource();
            breathing.setTitle("Tecnica de respiracion 4-6");
            breathing.setCategory(ResourceCategory.BREATHING);
            breathing.setDescription("Ejercicio de respiracion para reducir activacion fisiologica.");
            breathing.setUrl("https://mindup.local/resources/respiracion-4-6");
            breathing.setMinRiskLevel(RiskLevel.MEDIUM);

            SupportResource supportLine = new SupportResource();
            supportLine.setTitle("Canal de apoyo profesional prioritario");
            supportLine.setCategory(ResourceCategory.SUPPORT_LINE);
            supportLine.setDescription("Ruta interna para orientacion rapida por bienestar universitario.");
            supportLine.setUrl("https://mindup.local/resources/canal-prioritario");
            supportLine.setMinRiskLevel(RiskLevel.HIGH);

            SupportResource habits = new SupportResource();
            habits.setTitle("Plan semanal de habitos saludables");
            habits.setCategory(ResourceCategory.HABITS);
            habits.setDescription("Actividades de autocuidado, sueno y organizacion academica.");
            habits.setUrl("https://mindup.local/resources/habitos-saludables");
            habits.setMinRiskLevel(RiskLevel.LOW);

            supportResourceRepository.saveAll(List.of(meditation, breathing, supportLine, habits));
        };
    }
}
