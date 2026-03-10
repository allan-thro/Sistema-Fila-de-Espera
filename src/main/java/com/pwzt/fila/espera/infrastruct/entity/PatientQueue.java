package com.pwzt.fila.espera.infrastruct.entity;

import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Table(name = "patient_queues")
@Entity
@Getter

public class PatientQueue {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull @Enumerated(EnumType.STRING)
    private Category category;

    private long totalAttended = 0;

    private long totalWaitingTime = 0;

    public void updateMetrics(long seconds){
        totalWaitingTime += seconds;
        totalAttended += 1;
    }

}
