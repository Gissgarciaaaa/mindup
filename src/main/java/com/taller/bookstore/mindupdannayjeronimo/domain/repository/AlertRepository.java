package com.taller.bookstore.mindupdannayjeronimo.domain.repository;

import com.taller.bookstore.mindupdannayjeronimo.domain.model.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    List<Alert> findByStudentIdOrderByCreatedAtDesc(Long studentId);

    List<Alert> findAllByOrderByCreatedAtDesc();
}
