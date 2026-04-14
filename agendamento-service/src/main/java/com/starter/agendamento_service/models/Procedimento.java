package com.starter.agendamento_service.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.jmx.export.annotation.ManagedAttribute;
import org.springframework.stereotype.Service;

@Entity
@Getter
@Service
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Procedimento {
    @Id
    private Long procedimentoId;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;
}
