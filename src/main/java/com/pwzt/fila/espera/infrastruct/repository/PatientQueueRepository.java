package com.pwzt.fila.espera.infrastruct.repository;

import com.pwzt.fila.espera.infrastruct.entity.PatientQueue;
import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface PatientQueueRepository extends JpaRepository<PatientQueue, UUID> {
    PatientQueue findByCategory(Category category);
    boolean existsByCategory(Category category);
}
