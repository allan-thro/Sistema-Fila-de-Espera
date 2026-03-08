package com.pwzt.fila.espera.infrastruct.repository;

import com.pwzt.fila.espera.infrastruct.entity.PatientQueue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PatientQueueRepository extends JpaRepository<PatientQueue, UUID> {}
