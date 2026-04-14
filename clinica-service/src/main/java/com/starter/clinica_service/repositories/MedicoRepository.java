package com.starter.clinica_service.repositories;

import com.starter.clinica_service.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {
    Optional<Medico> findByEspecialidade(String especialidade);
    boolean existsByEspecialidade(String especialidade);
}
