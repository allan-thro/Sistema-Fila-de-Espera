package com.pwzt.fila.espera.infrastruct.entity;

import com.pwzt.fila.espera.infrastruct.dto.RequestInsertPatientDTO;
import com.pwzt.fila.espera.infrastruct.enumerator.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "history")
@Entity
@Getter

public class Event {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull
    private UUID patientId;

    @NotNull @Enumerated(EnumType.STRING)
    private Status status;

    @NotNull
    private LocalDateTime timestampIn;

    private LocalDateTime timestampOut = null;

    public Event(UUID patientId, Status status){
        this.patientId = patientId;
        this.status = status;
        this.timestampIn = LocalDateTime.now();
    }

}
