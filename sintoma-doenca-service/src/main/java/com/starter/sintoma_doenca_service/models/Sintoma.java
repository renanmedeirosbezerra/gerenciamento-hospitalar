package com.starter.sintoma_doenca_service.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Sintoma {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false)
    private Integer prioridade;

    @ManyToMany(mappedBy = "sintomas")
    @Builder.Default
    private Set<Doenca> doencas = new HashSet<>();

    @PreRemove
    private void removeAssociations() {
        for (Doenca doenca : doencas) {
            doenca.getSintomas().remove(this);
        }
    }
}