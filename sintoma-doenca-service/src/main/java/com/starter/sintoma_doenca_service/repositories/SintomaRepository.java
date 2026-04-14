package com.starter.sintoma_doenca_service.repositories;


import com.starter.sintoma_doenca_service.models.Sintoma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SintomaRepository extends JpaRepository<Sintoma, Long> {
    Optional<Sintoma> findByNome(String sintoma);
}
