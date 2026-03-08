package com.pwzt.fila.espera.infrastruct.enumerator;

import lombok.Getter;

@Getter

public enum Priority {

    CRITCAL(10),
    URGENT(8),
    SERIUS(6),
    REGULAR(4),
    STABLE(1);

    private final int value;

    Priority(int value) {
        this.value = value;
    }

}