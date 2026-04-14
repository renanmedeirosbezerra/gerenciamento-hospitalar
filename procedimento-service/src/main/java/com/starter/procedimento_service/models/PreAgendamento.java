package com.starter.procedimento_service.models;

import com.starter.procedimento_service.models.enums.Prioridade;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class PreAgendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long agendamentoId;

    @Column(nullable = false)
    private String pacienteCpf;

    @Column(nullable = false)
    private Long procedimentoId;

    @Column(nullable = false)
    private String procedimentoNome;

    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    private LocalDateTime horarioInicio;
}
