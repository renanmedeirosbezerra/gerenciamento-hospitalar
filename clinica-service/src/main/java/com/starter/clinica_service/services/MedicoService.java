package com.starter.clinica_service.services;

import com.starter.clinica_service.dto.ConsultaResponseDto;
import com.starter.clinica_service.dto.MedicoRequestDto;
import com.starter.clinica_service.dto.MedicoResponseDto;
import com.starter.clinica_service.exceptions.BusinessException;
import com.starter.clinica_service.exceptions.ResourceNotFoundException;
import com.starter.clinica_service.mappers.ConsultaMapper;
import com.starter.clinica_service.mappers.MedicoMapper;
import com.starter.clinica_service.models.Consulta;
import com.starter.clinica_service.models.Medico;
import com.starter.clinica_service.repositories.ConsultaRepository;
import com.starter.clinica_service.repositories.MedicoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedicoService {
    private final MedicoRepository medicoRepository;
    private final ConsultaRepository consultaRepository;

    public MedicoResponseDto criarMedico(MedicoRequestDto request, String emailHeader) {
        if(!emailHeader.equalsIgnoreCase(request.email())){
            throw new BusinessException("INVALID_EMAIL", "Email deve ser igual do login de usuário");
        }
        validarEspecialidadeUnica(request.especialidade());
        Medico medico = MedicoMapper.toEntity(request);
        medico = medicoRepository.save(medico);
        return MedicoMapper.toDto(medico);
    }

    public MedicoResponseDto buscarMedicoPorId(Long id) {
        return MedicoMapper.toDto(buscarPorId(id));
    }

    public List<MedicoResponseDto> buscarTodosMedicos() {
        List<Medico> medicos = medicoRepository.findAll();
        if (medicos.isEmpty()) {
            throw new ResourceNotFoundException("Nenhum médico encontrado.");
        }
        return medicos.stream()
                .map(MedicoMapper::toDto)
                .toList();
    }

    public List<ConsultaResponseDto> buscarConsultasPorEspecialidade(String especialidade) {
        Medico medico = medicoRepository.findByEspecialidade(especialidade)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Nenhum médico encontrado para a especialidade informada."));
        List<Consulta> consultas = consultaRepository.findAllByMedico(medico);
        if (consultas.isEmpty()) {
            throw new ResourceNotFoundException(
                    "Nenhuma consulta encontrada para a especialidade informada."
            );
        }

        return consultas.stream()
                .map(ConsultaMapper::toDto)
                .toList();
    }

    public MedicoResponseDto atualizarMedico(Long id, MedicoRequestDto request, String emailHeader) {
        if(!emailHeader.equalsIgnoreCase(request.email())){
            throw new BusinessException("INVALID_EMAIL", "Email deve ser igual do login de usuário");
        }
        Medico medico = buscarPorId(id);
        if (!medico.getEspecialidade().equalsIgnoreCase(request.especialidade())) {
            validarEspecialidadeUnica(request.especialidade());
        }
        medico.setNome(request.nome());
        medico.setEspecialidade(request.especialidade());
        medico.setEmail(request.email());
        medicoRepository.save(medico);
        return MedicoMapper.toDto(medico);
    }

    public void deletarMedico(Long id) {
        Medico medico = buscarPorId(id);
        medicoRepository.delete(medico);
    }

    private Medico buscarPorId(Long id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico não encontrado."));
    }

    private void validarEspecialidadeUnica(String specialty) {
        if (medicoRepository.existsByEspecialidade(specialty)) {
            throw new BusinessException("ESPECIALIDADE_CADASTRADA",
                    String.format("Já existe um médico cadastrado para a especialidade %s.", specialty));
        }
    }
}
