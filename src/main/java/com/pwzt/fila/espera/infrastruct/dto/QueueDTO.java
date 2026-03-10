package com.pwzt.fila.espera.infrastruct.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pwzt.fila.espera.infrastruct.enumerator.Category;

public record QueueDTO(
        Category category,
        @JsonProperty("total_attended") long totalAttended,
        @JsonProperty("avarege_waiting_time") String avaregeWaitingTime
) {}
