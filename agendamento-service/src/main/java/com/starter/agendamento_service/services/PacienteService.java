package com.starter.agendamento_service.services;

import com.starter.agendamento_service.dto.PacienteRequestDto;
import com.starter.agendamento_service.dto.PacienteResponseDto;
import com.starter.agendamento_service.dto.AtualizarPacienteRequestDto;
import com.starter.agendamento_service.exceptions.BusinessException;
import com.starter.agendamento_service.exceptions.ResourceNotFoundException;
import com.starter.agendamento_service.mappers.PacienteMapper;
import com.starter.agendamento_service.models.Paciente;
import com.starter.agendamento_service.repositories.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteService {
    private final PacienteRepository pacienteRepository;

    public PacienteResponseDto criarPaciente(PacienteRequestDto request) {
        if (pacienteRepository.existsByCpf(request.cpf())) {
            throw new BusinessException("CPF_CADASTRADO","Já existe um paciente cadastrado com este cpf.");
        }
        Paciente paciente = PacienteMapper.toEntity(request);
        pacienteRepository.save(paciente);
        return PacienteMapper.toDto(paciente);
    }

    public PacienteResponseDto buscarPacientePorId(Long id) {
        return PacienteMapper.toDto(getPaciente(id));
    }

    public List<PacienteResponseDto> buscarTodosPacientes() {
        return pacienteRepository.findAll()
                .stream()
                .map(PacienteMapper::toDto)
                .toList();
    }

    public PacienteResponseDto atualizarPaciente(Long id, AtualizarPacienteRequestDto requestDto) {
        Paciente paciente = getPaciente(id);
        paciente.setNome(requestDto.nome());
        paciente.setIdade(requestDto.idade());
        paciente.setSexo(requestDto.sexo());
        pacienteRepository.save(paciente);
        return PacienteMapper.toDto(paciente);
    }

    public void deletarPaciente(Long id) {
        Paciente paciente = getPaciente(id);
        pacienteRepository.delete(paciente);
    }

    private Paciente getPaciente(Long id) {
        return pacienteRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Paciente não encontrado."));
    }
}
