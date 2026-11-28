package projeto_prog_ii.service;

import projeto_prog_ii.dto.AlunoResponseDTO;
import projeto_prog_ii.dto.TurmaRequestDTO;
import projeto_prog_ii.dto.TurmaResponseDTO;
import projeto_prog_ii.model.Turma;

import java.util.List;

public interface TurmaService {

    TurmaResponseDTO createTurma(TurmaRequestDTO request);

    TurmaResponseDTO getTurma(Long id);

    List<TurmaResponseDTO> getTurmas();

    TurmaResponseDTO updateTurma(Long id, TurmaRequestDTO request);

    void deleteTurma(Long id);

    double calcularMediaTurma(Long id);

    AlunoResponseDTO searchAlunoTurma(Long turmaId, Long alunoId);

    /** Uso interno: contrato consumido pela SecretariaService. Devolve a entidade. */
    Turma buscarTurma(Long id);
}