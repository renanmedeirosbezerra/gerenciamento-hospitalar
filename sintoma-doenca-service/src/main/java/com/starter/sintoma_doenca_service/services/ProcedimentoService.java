package com.starter.sintoma_doenca_service.services;

import com.starter.sintoma_doenca_service.models.Procedimento;
import com.starter.sintoma_doenca_service.repositories.ProcedimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProcedimentoService {
    private final ProcedimentoRepository procedimentoRepository;

    public void criarProcedimento(Long id, String nome) {
        Procedimento procedimento = Procedimento.builder()
                .id(id)
                .nome(nome)
                .build();
        procedimentoRepository.save(procedimento);
    }

    public void atualizarProcedimento(Long id, String nome) {
        Procedimento procedimento = buscarPorId(id);
        procedimento.setId(id);
        procedimento.setNome(nome);
        procedimentoRepository.save(procedimento);
    }

    public void deletarProcedimento(Long id) {
        Procedimento procedimento = buscarPorId(id);
        procedimentoRepository.delete(procedimento);
    }

    public Procedimento buscarPorId(Long id){
        return procedimentoRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Procedimento não encontrado")
        );
    }
}
