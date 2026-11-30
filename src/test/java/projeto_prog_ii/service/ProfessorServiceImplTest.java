package projeto_prog_ii.matricula.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import projeto_prog_ii.dto.ProfessorRequestDTO;
import projeto_prog_ii.dto.ProfessorResponseDTO;
import projeto_prog_ii.exception.ResourceNotFoundException;
import projeto_prog_ii.mapper.ProfessorMapper;
import projeto_prog_ii.model.Professor;
import projeto_prog_ii.model.Turma;
import projeto_prog_ii.repository.ProfessorRepository;
import projeto_prog_ii.service.ProfessorServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProfessorServiceImplTest {

    @Mock
    private ProfessorRepository professorRepository;
    @Spy
    private ProfessorMapper professorMapper = new ProfessorMapper();

    @InjectMocks
    private ProfessorServiceImpl professorService;

    private Professor professor(long id) {
        Professor professor = new Professor();
        professor.setId(id);
        professor.setNome("Ana");
        professor.setMateria("Matemática");
        professor.setIdade(35);
        return professor;
    }

    @Test
    void createProfessor_salvaEDevolveDto() {
        when(professorRepository.save(any(Professor.class))).thenAnswer(inv -> {
            Professor p = inv.getArgument(0);
            p.setId(1L);
            return p;
        });

        ProfessorResponseDTO resposta =
                professorService.createProfessor(new ProfessorRequestDTO("Ana", "Matemática", 35));

        assertEquals(1L, resposta.id());
        assertEquals("Matemática", resposta.materia());
    }

    @Test
    void getProfessor_inexistente_lancaNaoEncontrado() {
        when(professorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> professorService.getProfessor(99L));
    }

    @Test
    void getProfessor_existente_devolveEntidade() {
        Professor professor = professor(1L);
        when(professorRepository.findById(1L)).thenReturn(Optional.of(professor));

        assertSame(professor, professorService.getProfessor(1L));
    }

    @Test
    void getProfessores_devolveListaDeDtos() {
        when(professorRepository.findAll()).thenReturn(List.of(professor(1L), professor(2L)));

        assertEquals(2, professorService.getProfessores().size());
    }

    @Test
    void updateProfessor_atualizaCampos() {
        Professor professor = professor(1L);
        when(professorRepository.findById(1L)).thenReturn(Optional.of(professor));
        when(professorRepository.save(professor)).thenReturn(professor);

        ProfessorResponseDTO resposta =
                professorService.updateProfessor(1L, new ProfessorRequestDTO("Bia", "Física", 40));

        assertEquals("Bia", resposta.nome());
        assertEquals("Física", resposta.materia());
        assertEquals(40, resposta.idade());
    }

    @Test
    void deleteProfessor_desvinculaTurmasAntesDeExcluir() {
        Professor professor = professor(1L);
        Turma turma = new Turma();
        turma.setProfessor(professor);
        professor.getTurmas().add(turma);
        when(professorRepository.findById(1L)).thenReturn(Optional.of(professor));

        professorService.deleteProfessor(1L);

        assertNull(turma.getProfessor());
        verify(professorRepository).delete(professor);
    }
}