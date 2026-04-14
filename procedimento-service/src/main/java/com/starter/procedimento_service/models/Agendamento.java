package com.starter.procedimento_service.models;

import com.starter.procedimento_service.models.enums.Prioridade;
import com.starter.procedimento_service.models.enums.Sexo;
import com.starter.procedimento_service.models.enums.TipoProcedimento;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Agendamento {
    @Id
    private Long id;

    @Column(nullable = false)
    private String pacienteNome;

    @Column(nullable = false)
    private String pacienteEmail;

    @Column(nullable = false)
    private String pacienteCpf;

    @Column(nullable = false)
    private Integer pacienteIdade;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Sexo pacienteSexo;

    @ManyToOne
    @JoinColumn(name = "procedimento_id")
    private Procedimento procedimento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoProcedimento tipoProcedimento;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    @Column(nullable = false)
    private LocalDateTime horarioInicio;

    @Column(nullable = false)
    private LocalDateTime horarioTermino;
}
