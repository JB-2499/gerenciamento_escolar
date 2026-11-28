package projeto_prog_ii.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import projeto_prog_ii.dto.ProfessorRequestDTO;
import projeto_prog_ii.dto.ProfessorResponseDTO;
import projeto_prog_ii.exception.ResourceNotFoundException;
import projeto_prog_ii.mapper.ProfessorMapper;
import projeto_prog_ii.model.Professor;
import projeto_prog_ii.repository.ProfessorRepository;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProfessorServiceImpl implements ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ProfessorMapper professorMapper;

    @Override
    public ProfessorResponseDTO createProfessor(ProfessorRequestDTO request) {
        Professor professor = professorMapper.toEntity(request);
        return professorMapper.toResponse(professorRepository.save(professor));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProfessorResponseDTO> getProfessores() {
        return professorRepository.findAll().stream().map(professorMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProfessorResponseDTO getProfessorResponse(Long id) {
        return professorMapper.toResponse(getProfessor(id));
    }

    @Override
    public ProfessorResponseDTO updateProfessor(Long id, ProfessorRequestDTO request) {
        Professor professor = getProfessor(id);
        professor.setNome(request.nome());
        professor.setMateria(request.materia());
        professor.setIdade(request.idade());
        return professorMapper.toResponse(professorRepository.save(professor));
    }

    @Override
    public void deleteProfessor(Long id) {
        Professor professor = getProfessor(id);
        professor.getTurmas().forEach(turma -> turma.setProfessor(null));
        professorRepository.delete(professor);
    }

    @Override
    @Transactional(readOnly = true)
    public Professor getProfessor(Long id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor não encontrado (id " + id + ")."));
    }
}