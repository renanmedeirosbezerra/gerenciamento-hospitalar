package com.starter.sintoma_doenca_service.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Procedimento {
    @Id
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @ManyToMany(mappedBy = "procedimentos")
    private List<Doenca> doencas = new ArrayList<>();

    @PreRemove
    private void removeAssociations() {
        for (Doenca doenca : doencas) {
            doenca.getProcedimentos().remove(this);
        }
    }
}