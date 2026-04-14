package com.starter.sintoma_doenca_service.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Doenca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "doenca_sintoma",
            joinColumns = @JoinColumn(name = "doenca_id"),
            inverseJoinColumns = @JoinColumn(name = "sintoma_id")
    )
    @Builder.Default
    private Set<Sintoma> sintomas = new HashSet<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "doenca_procedimento",
            joinColumns = @JoinColumn(name = "doenca_id"),
            inverseJoinColumns = @JoinColumn(name = "procedimento_id")
    )
    @Builder.Default
    private Set<Procedimento> procedimentos = new HashSet<>();

    @PreRemove
    private void removeAssociations() {
        for (Sintoma sintoma : sintomas) {
            sintoma.getDoencas().remove(this);
        }
        for (Procedimento procedimento : procedimentos) {
            procedimento.getDoencas().remove(this);
        }
    }
}