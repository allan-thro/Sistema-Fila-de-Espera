package com.pwzt.fila.espera.infrastruct.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import com.pwzt.fila.espera.infrastruct.enumerator.Priority;

public record RequestInsertPatientDTO(
        String name,
        Category category,
        Priority priority,
        @JsonAlias("contact") String email
) {}
