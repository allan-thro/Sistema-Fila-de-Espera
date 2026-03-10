package com.pwzt.fila.espera.infrastruct.enumerator;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter

public enum Priority {

    CRITCAL("critico", 10),
    URGENT("urgente", 8),
    SERIOUS("grave", 6),
    REGULAR("regular", 4),
    STABLE("estavel", 1);

    private final String priority;
    private final int value;

    @JsonValue
    public String getPriority(){
        return priority;
    }

}