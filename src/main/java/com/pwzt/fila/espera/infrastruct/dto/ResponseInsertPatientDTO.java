package com.pwzt.fila.espera.infrastruct.dto;

import java.util.UUID;

public record ResponseInsertPatientDTO(
        UUID id,
        long position
) {}
