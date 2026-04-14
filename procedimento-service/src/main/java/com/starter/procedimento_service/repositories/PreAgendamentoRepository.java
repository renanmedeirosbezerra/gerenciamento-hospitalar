package com.starter.procedimento_service.repositories;

import com.starter.procedimento_service.models.PreAgendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PreAgendamentoRepository extends JpaRepository<PreAgendamento, Long> {
}
