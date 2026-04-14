package com.starter.sintoma_doenca_service.services;

import com.starter.sintoma_doenca_service.dto.ClinicaRequestDto;
import com.starter.sintoma_doenca_service.dto.ClinicaResponseDto;
import com.starter.sintoma_doenca_service.dto.DoencaRequestDto;
import com.starter.sintoma_doenca_service.dto.DoencaResponseDto;
import com.starter.sintoma_doenca_service.exceptions.ResourceNotFoundException;
import com.starter.sintoma_doenca_service.mappers.DoencaMapper;
import com.starter.sintoma_doenca_service.models.Doenca;
import com.starter.sintoma_doenca_service.models.Procedimento;
import com.starter.sintoma_doenca_service.models.Sintoma;
import com.starter.sintoma_doenca_service.models.enums.Prioridade;
import com.starter.sintoma_doenca_service.repositories.DoencaRepository;
import com.starter.sintoma_doenca_service.repositories.ProcedimentoRepository;
import com.starter.sintoma_doenca_service.repositories.SintomaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoencaService {
    private final DoencaRepository doencaRepository;
    private final SintomaRepository sintomaRepository;
    private final ProcedimentoRepository procedimentoRepository;

    public DoencaResponseDto criarDoenca(DoencaRequestDto request) {
        return DoencaMapper.toDto(doencaRepository.save(DoencaMapper.toEntity(request)));
    }

    public List<DoencaResponseDto> buscarTodos() {
        List<Doenca> doencasList = doencaRepository.findAll();
        return doencasList.stream().map(DoencaMapper::toDto).toList();
    }

    public DoencaResponseDto buscarPorId(Long id) {
        return DoencaMapper.toDto(buscarDoencaPorId(id));
    }

    public DoencaResponseDto atualizarDoenca(Long id, DoencaRequestDto request) {
        Doenca doenca = buscarDoencaPorId(id);
        doenca.setNome(request.nome());
        return DoencaMapper.toDto(doencaRepository.save(doenca));
    }

    public void deletarDoenca(Long id) {
        Doenca doenca = buscarDoencaPorId(id);
        doencaRepository.delete(doenca);
    }

    public DoencaResponseDto relacionarSintoma(Long doencaId, Long sintomaId) {
        Doenca doenca = buscarDoencaPorId(doencaId);
        Sintoma sintoma = sintomaRepository.findById(sintomaId)
                .orElseThrow(() -> new ResourceNotFoundException("Sintoma não encontrado"));
        if (!doenca.getSintomas().contains(sintoma)) {
            doenca.getSintomas().add(sintoma);
            doencaRepository.save(doenca);
        }
        return DoencaMapper.toDto(doenca);
    }

    public DoencaResponseDto removerSintoma(Long doencaId, Long sintomaId) {
        Doenca doenca = buscarDoencaPorId(doencaId);
        Sintoma sintoma = sintomaRepository.findById(sintomaId)
                .orElseThrow(() -> new ResourceNotFoundException("Sintoma não encontrado"));
        doenca.getSintomas().remove(sintoma);
        return DoencaMapper.toDto(doencaRepository.save(doenca));
    }

    public ClinicaResponseDto buscarPorSintomas(ClinicaRequestDto request) {
        List<Sintoma> sintomas = request.sintomas().stream()
                .map(this::findBySintoma)
                .toList();
        Prioridade prioridade = calcularPrioridade(sintomas);

        Set<Doenca> doencasRelacionadas = sintomas.stream()
                .flatMap(sintoma -> sintoma.getDoencas().stream())
                .collect(Collectors.toSet());

        Set<Procedimento> procedimentosIndicados = doencasRelacionadas.stream()
                .flatMap(doenca -> doenca.getProcedimentos().stream())
                .collect(Collectors.toSet());
        return ClinicaResponseDto.builder()
                .doencasRelacionadas(doencasRelacionadas.stream()
                        .map(Doenca::getNome).toList())
                .procedimentosIds(procedimentosIndicados.stream()
                        .map(Procedimento::getId).toList())
                .prioridade(prioridade)
                .build();
    }

    private Sintoma findBySintoma(String sintoma){
        return sintomaRepository.findByNome(sintoma).orElseThrow(
                () -> new ResourceNotFoundException("Não encontrado o sintoma " + sintoma + " cadastrado no banco de dados")
        );
    }

    private Prioridade calcularPrioridade(List<Sintoma> sintomas) {
        int countPrioridade2 = 0;
        for (Sintoma s : sintomas) {
            if (s.getPrioridade() == 3) {
                return Prioridade.EMERGENCIAL;
            }
            if (s.getPrioridade() == 2) {
                countPrioridade2++;
                if (countPrioridade2 >= 3) {
                    return Prioridade.EMERGENCIAL;
                }
            }
        }
        return Prioridade.NORMAL;
    }

    public DoencaResponseDto relacionarProcedimento(Long doencaId, Long procedimentoId) {
        Doenca doenca = buscarDoencaPorId(doencaId);
        Procedimento procedimento = procedimentoRepository.findById(procedimentoId)
                .orElseThrow(() -> new ResourceNotFoundException("Procedimento não encontrado"));
        if (!doenca.getProcedimentos().contains(procedimento)) {
            doenca.getProcedimentos().add(procedimento);
            doencaRepository.save(doenca);
        }
        return DoencaMapper.toDto(doenca);
    }

    public DoencaResponseDto removerProcedimento(Long doencaId, Long procedimentoId) {
        Doenca doenca = buscarDoencaPorId(doencaId);
        Procedimento procedimento = procedimentoRepository.findById(procedimentoId)
                .orElseThrow(() -> new ResourceNotFoundException("Procedimento não encontrado"));
        doenca.getProcedimentos().remove(procedimento);
        return DoencaMapper.toDto(doencaRepository.save(doenca));
    }

    public Doenca buscarDoencaPorId(Long id){
        return doencaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doença não encontrada"));
    }
}