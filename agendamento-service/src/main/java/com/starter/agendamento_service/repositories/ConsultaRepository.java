package com.starter.agendamento_service.repositories;

import com.starter.agendamento_service.models.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    @Query("""
        SELECT c.id
        FROM Consulta c
        WHERE c.paciente.id = :pacienteId
    """)
    List<Long> findIdsByPacienteId(@Param("pacienteId") Long pacienteId);

}
