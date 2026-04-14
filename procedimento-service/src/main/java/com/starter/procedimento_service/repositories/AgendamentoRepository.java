package com.starter.procedimento_service.repositories;

import com.starter.procedimento_service.models.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    @Query("""
       SELECT r FROM Agendamento r
       WHERE r.horarioInicio < :fim
         AND r.horarioTermino > :inicio
         AND r.procedimento.id = :codigo
       """)
    List<Agendamento> findConflitosLE(
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim,
            @Param("codigo") Long procedimentoId
    );

    @Query("""
       SELECT r FROM Agendamento r
       WHERE r.horarioInicio < :fim
         AND r.horarioTermino > :inicio
         AND r.tipoProcedimento = com.starter.procedimento_service.models.enums.TipoProcedimento.CC
       """)
    List<Agendamento> findConflitosCC(
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim
    );
}
