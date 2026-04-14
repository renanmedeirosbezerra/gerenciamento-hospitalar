package com.starter.agendamento_service.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Consulta {
    @Id
    Long consultaId;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    Paciente paciente;
}
