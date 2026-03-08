package com.pwzt.fila.espera.infrastruct.enumerator;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Category {

    SURGERY("cirurgia"),
    EMERGENCY("emergencia"),
    CONSULTATION("consulta");

    private final String category;

    Category(String category){
        this.category = category;
    }

    @JsonValue
    public String getcategory(){
        return category;
    }

}
