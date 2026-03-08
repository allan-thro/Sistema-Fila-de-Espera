package com.pwzt.fila.espera.infrastruct.repository;

import com.pwzt.fila.espera.infrastruct.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {}
