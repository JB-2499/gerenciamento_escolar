package projeto_prog_ii.facade;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import projeto_prog_ii.dto.MensagemResponseDTO;
import projeto_prog_ii.dto.TurmaResponseDTO;
import projeto_prog_ii.exception.BusinessRuleException;
import projeto_prog_ii.exception.ConflictException;
import projeto_prog_ii.mapper.TurmaMapper;
import projeto_prog_ii.matricula.RegrasMatricula;
import projeto_prog_ii.model.Aluno;
import projeto_prog_ii.model.Professor;
import projeto_prog_ii.model.Turma;
import projeto_prog_ii.service.AlunoService;
import projeto_prog_ii.service.ProfessorService;
import projeto_prog_ii.service.TurmaService;

@Service
@Transactional
@RequiredArgsConstructor
public class SecretariaFacadeImpl implements SecretariaFacade {

    private final RegrasMatricula regrasMatricula;
    private final TurmaService turmaService;
    private final ProfessorService professorService;
    private final AlunoService alunoService;
    private final TurmaMapper turmaMapper;

    @Override
    public TurmaResponseDTO matricularAluno(Long turmaId, Long alunoId) {
        Turma turma = turmaService.buscarTurma(turmaId);
        Aluno aluno = alunoService.buscarEntidadePorId(alunoId);

        regrasMatricula.validarMatricula(aluno, turma);

        aluno.setTurma(turma);
        turma.getAlunos().add(aluno);
        return turmaMapper.toResponse(turma);
    }

    @Override
    public MensagemResponseDTO transferirAluno(Long alunoId, Long turmaOrigemId, Long turmaDestinoId) {
        if (turmaOrigemId.equals(turmaDestinoId)) {
            throw new BusinessRuleException("A turma de origem não pode ser a mesma de destino.");
        }

        Turma origem = turmaService.buscarTurma(turmaOrigemId);
        Turma destino = turmaService.buscarTurma(turmaDestinoId);
        Aluno aluno = alunoService.buscarEntidadePorId(alunoId);

        if (aluno.getTurma() == null || !aluno.getTurma().getId().equals(turmaOrigemId)) {
            throw new BusinessRuleException("Este aluno não está na turma de origem.");
        }
        regrasMatricula.validarTransferencia(aluno, destino);

        aluno.setTurma(destino);
        origem.getAlunos().removeIf(a -> a.getId().equals(alunoId));
        destino.getAlunos().add(aluno);

        return new MensagemResponseDTO("Transferência do(a) aluno(a) realizada com sucesso.");
    }

    @Override
    public TurmaResponseDTO atribuirProfessor(Long turmaId, Long professorId) {
        Turma turma = turmaService.buscarTurma(turmaId);
        Professor professor = professorService.getProfessor(professorId);

        if (turma.getProfessor() != null) {
            throw new ConflictException("A turma já possui um professor. Use a troca de professor.");
        }

        turma.setProfessor(professor);
        return turmaMapper.toResponse(turma);
    }

    @Override
    public TurmaResponseDTO trocarProfessor(Long turmaId, Long novoProfessorId) {
        Turma turma = turmaService.buscarTurma(turmaId);
        Professor novo = professorService.getProfessor(novoProfessorId);

        Professor atual = turma.getProfessor();
        if (atual != null && atual.getId().equals(novoProfessorId)) {
            throw new ConflictException("O novo professor já é o professor da turma.");
        }

        turma.setProfessor(novo);
        return turmaMapper.toResponse(turma);
    }

    @Override
    public TurmaResponseDTO removerProfessor(Long turmaId) {
        Turma turma = turmaService.buscarTurma(turmaId);

        if (turma.getProfessor() == null) {
            throw new BusinessRuleException("A turma não possui professor atribuído.");
        }

        turma.setProfessor(null);
        return turmaMapper.toResponse(turma);
    }
}