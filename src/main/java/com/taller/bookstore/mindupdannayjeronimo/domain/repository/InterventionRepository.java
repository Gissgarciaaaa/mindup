package com.taller.bookstore.mindupdannayjeronimo.domain.repository;

import com.taller.bookstore.mindupdannayjeronimo.domain.model.Intervention;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterventionRepository extends JpaRepository<Intervention, Long> {

    List<Intervention> findByStudentIdOrderByCreatedAtDesc(Long studentId);
}
