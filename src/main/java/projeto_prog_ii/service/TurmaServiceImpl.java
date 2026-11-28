package projeto_prog_ii.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import projeto_prog_ii.dto.AlunoResponseDTO;
import projeto_prog_ii.dto.TurmaRequestDTO;
import projeto_prog_ii.dto.TurmaResponseDTO;
import projeto_prog_ii.exception.ConflictException;
import projeto_prog_ii.exception.ResourceNotFoundException;
import projeto_prog_ii.mapper.AlunoMapper;
import projeto_prog_ii.mapper.TurmaMapper;
import projeto_prog_ii.model.Aluno;
import projeto_prog_ii.model.Professor;
import projeto_prog_ii.model.Turma;
import projeto_prog_ii.repository.TurmaRepository;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class TurmaServiceImpl implements TurmaService {

    private final TurmaRepository turmaRepository;
    private final ProfessorService professorService;
    private final TurmaMapper turmaMapper;
    private final AlunoMapper alunoMapper;

    @Override
    public TurmaResponseDTO createTurma(TurmaRequestDTO request) {
        Turma turma = turmaMapper.toEntity(request);
        turma.setProfessor(buscarProfessor(request.professorId()));
        return turmaMapper.toResponse(turmaRepository.save(turma));
    }

    @Override
    @Transactional(readOnly = true)
    public TurmaResponseDTO getTurma(Long id) {
        return turmaMapper.toResponse(buscarTurma(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TurmaResponseDTO> getTurmas() {
        return turmaRepository.findAll().stream().map(turmaMapper::toResponse).toList();
    }

    @Override
    public TurmaResponseDTO updateTurma(Long id, TurmaRequestDTO request) {
        Turma turma = buscarTurma(id);
        turma.setNome(request.nome());
        turma.setProfessor(buscarProfessor(request.professorId()));
        return turmaMapper.toResponse(turmaRepository.save(turma));
    }

    @Override
    public void deleteTurma(Long id) {
        Turma turma = buscarTurma(id);
        if (!turma.getAlunos().isEmpty()) {
            throw new ConflictException(
                    "A turma possui alunos matriculados. Transfira ou remova os alunos antes de excluí-la.");
        }
        turmaRepository.delete(turma);
    }

    @Override
    @Transactional(readOnly = true)
    public double calcularMediaTurma(Long id) {
        return buscarTurma(id).getAlunos().stream()
                .mapToDouble(Aluno::getMedia)
                .average()
                .orElse(0.0);
    }

    @Override
    @Transactional(readOnly = true)
    public AlunoResponseDTO searchAlunoTurma(Long turmaId, Long alunoId) {
        Aluno aluno = buscarTurma(turmaId).getAlunos().stream()
                .filter(a -> a.getId().equals(alunoId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aluno não encontrado nesta turma (id " + alunoId + ")."));
        return alunoMapper.toResponse(aluno);
    }

    @Override
    @Transactional(readOnly = true)
    public Turma buscarTurma(Long id) {
        return turmaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Turma não encontrada (id " + id + ")."));
    }

    private Professor buscarProfessor(Long professorId) {
        return professorId != null ? professorService.getProfessor(professorId) : null;
    }
}