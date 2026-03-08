package com.pwzt.fila.espera.infrastruct.entity;

import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

@Table(name = "patient_queues")
@Entity

public class PatientQueue {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull @Enumerated(EnumType.STRING)
    private Category category;

    private List<UUID> patientList;

    private long totalPatients = 0;

    private long totalWaitingTime = 0;

}
