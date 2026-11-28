package projeto_prog_ii.service;

import projeto_prog_ii.dto.MensagemResponseDTO;
import projeto_prog_ii.dto.TurmaResponseDTO;

public interface SecretariaService {
    TurmaResponseDTO matricularAluno(Long turmaId, Long alunoId);
    MensagemResponseDTO transferirAluno(Long alunoId, Long turmaOrigemId, Long turmaDestinoId);
    TurmaResponseDTO atribuirProfessor(Long turmaId, Long professorId);
    TurmaResponseDTO trocarProfessor(Long turmaId, Long novoProfessorId);
    TurmaResponseDTO removerProfessor(Long turmaId);
}