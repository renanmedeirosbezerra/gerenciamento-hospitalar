package com.starter.sintoma_doenca_service.repositories;

import com.starter.sintoma_doenca_service.models.Doenca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoencaRepository extends JpaRepository<Doenca, Long> {
}
