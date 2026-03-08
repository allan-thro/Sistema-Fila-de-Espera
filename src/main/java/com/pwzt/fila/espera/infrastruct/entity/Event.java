package com.pwzt.fila.espera.infrastruct.entity;

import com.pwzt.fila.espera.infrastruct.enumerator.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "history")
@Entity

public class Event {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull
    private UUID client_id;

    @NotNull @Enumerated(EnumType.STRING)
    private Status status;

    @NotNull
    private LocalDateTime timestampIn;

    private LocalDateTime timestampOut;

}
