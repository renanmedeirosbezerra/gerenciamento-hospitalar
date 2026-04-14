package com.starter.clinica_service.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PreConsulta {
        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private Long consultaId;

        @Column(nullable = false)
        private String pacienteCpf;

        @Column(nullable = false)
        private Long medicoId;

        @Column(nullable = false)
        private LocalDateTime horarioInicio;
}
