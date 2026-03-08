package com.pwzt.fila.espera.infrastruct.entity;

import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import com.pwzt.fila.espera.infrastruct.enumerator.Priority;
import com.pwzt.fila.espera.infrastruct.enumerator.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@Table(name = "patients")
@Entity

public class Patient {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull
    private String name;

    @NotNull @Enumerated(EnumType.STRING)
    private Category category;

    @NotNull @Enumerated(EnumType.STRING)
    private Priority priority;

    @NotNull @Enumerated(EnumType.STRING)
    private Status status;

}
