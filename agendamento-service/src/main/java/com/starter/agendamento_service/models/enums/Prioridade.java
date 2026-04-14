package com.starter.agendamento_service.models.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Prioridade {
    NORMAL,
    EMERGENCIAL;

    @JsonCreator
    public static Prioridade from(String value) {
        return Prioridade.valueOf(value.toUpperCase());
    }
}
