package com.pwzt.fila.espera.infrastruct.enumerator;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

public enum Category {

    SURGERY("cirurgia", "service.surgery", "queue.surgery"),
    EMERGENCY("emergencia", "service.emergency", "queue.emergency"),
    CONSULTATION("consulta", "service.consultation", "queue.consultation");

    @Getter private final String routingKey;
    @Getter private final String queueName;
    private final String category;

    Category(String category, String routingKey, String queueName){
        this.routingKey = routingKey;
        this.queueName = queueName;
        this.category = category;
    }

    @JsonCreator
    public static Category fromString(String value){
        for(Category c : Category.values()){
            if(c.category.equalsIgnoreCase(value)) return c;
        }
        throw new RuntimeException("Categoria não encotrada");
    }

    @JsonValue
    public String getCategory(){
        return category;
    }

}
