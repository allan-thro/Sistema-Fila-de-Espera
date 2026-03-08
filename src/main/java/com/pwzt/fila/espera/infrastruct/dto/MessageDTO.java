package com.pwzt.fila.espera.infrastruct.dto;

import com.pwzt.fila.espera.infrastruct.enumerator.Category;

import java.util.UUID;

public record MessageDTO(
        UUID eventId,
        UUID clientId,
        Category category
) {}
