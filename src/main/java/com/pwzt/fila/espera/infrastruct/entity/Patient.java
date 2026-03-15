package com.pwzt.fila.espera.infrastruct.entity;

import com.pwzt.fila.espera.infrastruct.dto.RequestInsertPatientDTO;
import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import com.pwzt.fila.espera.infrastruct.enumerator.Priority;
import com.pwzt.fila.espera.infrastruct.enumerator.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "patients", indexes = {
        @Index(name = "active_queue", columnList = "category, status")
})

@NoArgsConstructor
@Setter
@Getter

public class Patient {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull
    private String name;

    @NotNull
    private String email;

    @NotNull @Enumerated(EnumType.STRING)
    private Category category;

    @NotNull @Enumerated(EnumType.STRING)
    private Priority priority;

    @NotNull @Enumerated(EnumType.STRING)
    private Status status;

    @NotNull
    private LocalDateTime timestampIn;

    private LocalDateTime timestampOut = null;

    public Patient(RequestInsertPatientDTO patientDTO){
        this.timestampIn = LocalDateTime.now();
        this.category = patientDTO.category();
        this.priority = patientDTO.priority();
        this.email = patientDTO.email();
        this.name = patientDTO.name();
        this.status = Status.WAITING;
    }

}
