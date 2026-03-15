package com.pwzt.fila.espera.infrastruct.entity;

import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import com.pwzt.fila.espera.infrastruct.enumerator.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "history")
@Entity

@NoArgsConstructor
@Setter
@Getter

public class History {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull @Column(unique = true)
    private UUID patientId;

    @NotNull
    private LocalDateTime timestampIn;

    private LocalDateTime timestampOut = null;

    public History(UUID patientId, LocalDateTime timestampIn){
        this.patientId = patientId;
        this.timestampIn = timestampIn;
        this.timestampOut = LocalDateTime.now();
    }

}
