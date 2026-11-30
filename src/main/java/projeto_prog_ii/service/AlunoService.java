package projeto_prog_ii.service;

import projeto_prog_ii.dto.AlunoRequestDTO;
import projeto_prog_ii.dto.AlunoResponseDTO;
import projeto_prog_ii.model.Aluno;

import java.util.List;

public interface AlunoService {
    AlunoResponseDTO createAluno(AlunoRequestDTO request);
    AlunoResponseDTO getAluno(Long id);
    List<AlunoResponseDTO> getAlunos();
    AlunoResponseDTO updateAluno(Long id, AlunoRequestDTO request);
    void deleteAluno(Long id);

    Aluno buscarEntidadePorId(Long id);
  }