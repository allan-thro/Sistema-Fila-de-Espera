package com.pwzt.fila.espera.infrastruct.dto;

import com.pwzt.fila.espera.infrastruct.enumerator.Priority;

import java.util.UUID;

public record PatientDTO(
        UUID id,
        String name,
        long position,
        Priority priority
) {}
