package com.starter.agendamento_service.repositories;

import com.starter.agendamento_service.models.Procedimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProcedimentoRepository extends JpaRepository<Procedimento, Long> {
    @Query("""
        SELECT p.id
        FROM Procedimento p
        WHERE p.paciente.id = :pacienteId
    """)
    List<Long> findIdsByPacienteId(@Param("pacienteId") Long pacienteId);

}
