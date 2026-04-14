package com.starter.clinica_service.repositories;

import com.starter.clinica_service.models.Consulta;
import com.starter.clinica_service.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    @Query("""
    SELECT c FROM Consulta c
    WHERE c.medico = :medicoId
      AND c.horarioInicio < :fim
      AND c.horarioTermino > :inicio
""")
    List<Consulta> findConflicts(
            @Param("medicoId") Medico medico,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim
    );
    List<Consulta> findAllByMedico(Medico medico);
}
