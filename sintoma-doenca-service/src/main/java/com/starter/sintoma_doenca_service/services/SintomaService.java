package com.starter.sintoma_doenca_service.services;

import com.starter.sintoma_doenca_service.dto.SintomaRequestDto;
import com.starter.sintoma_doenca_service.dto.SintomaResponseDto;
import com.starter.sintoma_doenca_service.exceptions.ResourceNotFoundException;
import com.starter.sintoma_doenca_service.mappers.SintomaMapper;
import com.starter.sintoma_doenca_service.models.Sintoma;
import com.starter.sintoma_doenca_service.repositories.SintomaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SintomaService {
    private final SintomaRepository sintomaRepository;

    public SintomaResponseDto criarSintoma(SintomaRequestDto request) {
        Sintoma sintoma = SintomaMapper.toEntity(request);
        return SintomaMapper.toDto(sintomaRepository.save(sintoma));
    }

    public List<SintomaResponseDto> buscarTodosSintomas() {
        List<Sintoma> sintomasList = sintomaRepository.findAll();
        return sintomasList.stream().map(SintomaMapper::toDto).toList();
    }

    public SintomaResponseDto buscarSintomaPorId(Long id) {
        Sintoma sintoma = getById(id);
        return SintomaMapper.toDto(sintoma);
    }

    public SintomaResponseDto atualizarSintoma(Long id, SintomaRequestDto request) {
        Sintoma sintoma = getById(id);
        sintoma.setNome(request.nome());
        sintoma.setPrioridade(request.prioridade());
        return SintomaMapper.toDto(sintomaRepository.save(sintoma));
    }

    public void deletarSintoma(Long id) {
        Sintoma sintoma = getById(id);
        sintomaRepository.delete(sintoma);
    }

    public Sintoma getById(Long id){
        return sintomaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sintoma não encontrado"));
    }
}