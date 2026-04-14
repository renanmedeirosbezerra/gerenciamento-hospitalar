package com.starter.procedimento_service.models;

import com.starter.procedimento_service.models.enums.TipoProcedimento;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Procedimento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private Integer duracaoMin;

    @Column(nullable = false)
    private TipoProcedimento tipoProcedimento;

    @Column(nullable = false)
    private boolean isHighComplexity;

    @OneToMany(mappedBy = "procedimento", cascade = CascadeType.ALL)
    private Set<Agendamento> reservas;
}
