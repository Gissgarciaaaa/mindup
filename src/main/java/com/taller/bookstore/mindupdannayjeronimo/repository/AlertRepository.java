package com.taller.bookstore.mindupdannayjeronimo.repository;

import com.taller.bookstore.mindupdannayjeronimo.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    List<Alert> findByStudentIdOrderByCreatedAtDesc(Long studentId);

    List<Alert> findAllByOrderByCreatedAtDesc();
}

