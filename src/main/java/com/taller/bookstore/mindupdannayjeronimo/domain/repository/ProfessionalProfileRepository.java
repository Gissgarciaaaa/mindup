package com.taller.bookstore.mindupdannayjeronimo.domain.repository;

import com.taller.bookstore.mindupdannayjeronimo.domain.model.ProfessionalProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfessionalProfileRepository extends JpaRepository<ProfessionalProfile, Long> {

    Optional<ProfessionalProfile> findByUserId(Long userId);
}
