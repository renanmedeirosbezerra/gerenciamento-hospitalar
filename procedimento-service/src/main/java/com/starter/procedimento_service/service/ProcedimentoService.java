package com.starter.procedimento_service.service;

import com.starter.procedimento_service.messaging.ProcedimentoProducer;
import com.starter.procedimento_service.repositories.ProcedimentoRepository;
import com.starter.procedimento_service.dto.ProcedimentoRequestDto;
import com.starter.procedimento_service.dto.ProcedimentoResponseDto;
import com.starter.procedimento_service.exceptions.BusinessException;
import com.starter.procedimento_service.exceptions.ResourceNotFoundException;
import com.starter.procedimento_service.mappers.ProcedimentoMapper;
import com.starter.procedimento_service.models.Procedimento;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProcedimentoService {
    private final ProcedimentoRepository procedimentoRepository;
    private final ProcedimentoProducer producer;

    public ProcedimentoResponseDto criarProcedimento(ProcedimentoRequestDto requestDto) {
        Optional<Procedimento> procedure = procedimentoRepository.findByNome(requestDto.nome());
        if(procedure.isPresent()) throw new BusinessException("CONFLITO", "Procedimento de mesmo nome já cadastrado.");
        Procedimento newProcedure = ProcedimentoMapper.toEntity(requestDto);
        Procedimento savedProcedure = procedimentoRepository.save(newProcedure);
        producer.enviarCriarProcedimento(savedProcedure);
        return ProcedimentoMapper.toDto(savedProcedure);
    }

    public ProcedimentoResponseDto buscarProcedimentoPorId(Long id) {
        Procedimento procedure = procedimentoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Procedimento não encontrado."));
        return ProcedimentoMapper.toDto(procedure);
    }

    public List<ProcedimentoResponseDto> buscarTodosProcedimentos() {
        return procedimentoRepository.findAll()
                .stream()
                .map(ProcedimentoMapper::toDto)
                .toList();
    }

    public ProcedimentoResponseDto atualizarProcedimento(Long id, ProcedimentoRequestDto dto) {
        Procedimento procedure = procedimentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Procedimento não encontrado."));

        procedure.setNome(dto.nome());
        procedure.setDuracaoMin(dto.duracaoMinutos());
        procedure.setTipoProcedimento(dto.tipoProcedimento());
        procedure.setHighComplexity(dto.altaComplexidade());
        Procedimento savedProcedure = procedimentoRepository.save(procedure);
        producer.enviarAtualizarProcedimento(savedProcedure);
        return ProcedimentoMapper.toDto(savedProcedure);
    }

    public void deletarProcedimento(Long id) {
        Procedimento procedure = procedimentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Procedimento não encontrado."));
        producer.enviarDeletarProcedimento(procedure);
        procedimentoRepository.delete(procedure);
    }
}
