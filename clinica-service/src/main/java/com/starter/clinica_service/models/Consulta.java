package com.starter.clinica_service.models;

import com.starter.clinica_service.models.enums.Sexo;
import com.starter.clinica_service.models.enums.StatusConsulta;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Consulta {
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

    @Enumerated(EnumType.STRING)
    private Sexo pacienteSexo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id")
    private Medico medico;

    @Enumerated(EnumType.STRING)
    private StatusConsulta status;

    @Column(nullable = false)
    private LocalDateTime horarioInicio;

    @Column(nullable = false)
    private LocalDateTime horarioTermino;
}
