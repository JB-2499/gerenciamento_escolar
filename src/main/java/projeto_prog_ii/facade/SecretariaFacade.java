package projeto_prog_ii.facade;

import projeto_prog_ii.dto.MensagemResponseDTO;
import projeto_prog_ii.dto.TurmaResponseDTO;

public interface SecretariaFacade {
    TurmaResponseDTO matricularAluno(Long turmaId, Long alunoId);
    MensagemResponseDTO transferirAluno(Long alunoId, Long turmaOrigemId, Long turmaDestinoId);
    TurmaResponseDTO atribuirProfessor(Long turmaId, Long professorId);
    TurmaResponseDTO trocarProfessor(Long turmaId, Long novoProfessorId);
    TurmaResponseDTO removerProfessor(Long turmaId);
}