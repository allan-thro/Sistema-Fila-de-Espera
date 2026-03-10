package com.pwzt.fila.espera.infrastruct.repository;

import com.pwzt.fila.espera.infrastruct.entity.Patient;
import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {
    @Query("SELECT p FROM Patient p WHERE p.category = :category AND p.status = 'WAITING'")
    List<Patient> listWaitingPatientByCategory(@Param("category") Category category);
}
