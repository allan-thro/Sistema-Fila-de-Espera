package com.pwzt.fila.espera.infrastruct.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import java.time.Duration;

public record ResponsePositionDTO(
        long position,
        @JsonProperty("estimated_time") String estimatedTime
) {}
