package com.starter.clinica_service.repositories;

import com.starter.clinica_service.models.PreConsulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PreConsultaRepository extends JpaRepository<PreConsulta, Long> {
}
