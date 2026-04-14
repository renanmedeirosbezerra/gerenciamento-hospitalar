package com.starter.procedimento_service.models.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Sexo {
    MASCULINO,
    FEMININO,
    OUTRO;

    @JsonCreator
    public static Sexo from(String value) {
        return Sexo.valueOf(value.toUpperCase());
    }
}
