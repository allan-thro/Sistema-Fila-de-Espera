package com.pwzt.fila.espera.infrastruct.enumerator;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Status {

    WAINTNIG("esperando"),
    ATTENDED("atendido"),
    CANCELED("cancelado");

    private final String status;

    Status(String status){
        this.status = status;
    }

    @JsonValue
    public String getStatus(){
        return this.status;
    }

}
