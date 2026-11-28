package projeto_prog_ii.matricula.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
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
import projeto_prog_ii.service.ProfessorService;
import projeto_prog_ii.service.TurmaServiceImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TurmaServiceImplTest {

    @Mock
    private TurmaRepository turmaRepository;
    @Mock
    private ProfessorService professorService;
    @Spy
    private TurmaMapper turmaMapper = new TurmaMapper();
    @Spy
    private AlunoMapper alunoMapper = new AlunoMapper();

    @InjectMocks
    private TurmaServiceImpl turmaService;

    private Turma turma(long id, String nome) {
        Turma turma = new Turma();
        turma.setId(id);
        turma.setNome(nome);
        return turma;
    }

    private Aluno aluno(long id, double media) {
        Aluno aluno = new Aluno();
        aluno.setId(id);
        aluno.setNome("Aluno " + id);
        aluno.setMedia(media);
        return aluno;
    }

    @Test
    void createTurma_comProfessor_vinculaProfessor() {
        Professor professor = new Professor();
        professor.setId(7L);
        professor.setNome("Ana");
        when(professorService.getProfessor(7L)).thenReturn(professor);
        when(turmaRepository.save(any(Turma.class))).thenAnswer(inv -> {
            Turma t = inv.getArgument(0);
            t.setId(1L);
            return t;
        });

        TurmaResponseDTO resposta = turmaService.createTurma(new TurmaRequestDTO("6º Ano A", 7L));

        assertEquals(1L, resposta.id());
        assertEquals("6º Ano A", resposta.nome());
        assertEquals(7L, resposta.professor().id());
    }

    @Test
    void createTurma_semProfessor_naoConsultaProfessorService() {
        when(turmaRepository.save(any(Turma.class))).thenAnswer(inv -> inv.getArgument(0));

        TurmaResponseDTO resposta = turmaService.createTurma(new TurmaRequestDTO("6º Ano A", null));

        assertNull(resposta.professor());
        verifyNoInteractions(professorService);
    }

    @Test
    void getTurma_inexistente_lancaNaoEncontrado() {
        when(turmaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> turmaService.getTurma(99L));
    }

    @Test
    void buscarTurma_existente_devolveEntidade() {
        Turma turma = turma(1L, "6º Ano A");
        when(turmaRepository.findById(1L)).thenReturn(Optional.of(turma));

        assertSame(turma, turmaService.buscarTurma(1L));
    }

    @Test
    void updateTurma_atualizaNomeERemoveProfessorQuandoIdNulo() {
        Turma turma = turma(1L, "Antigo");
        turma.setProfessor(new Professor());
        when(turmaRepository.findById(1L)).thenReturn(Optional.of(turma));
        when(turmaRepository.save(turma)).thenReturn(turma);

        TurmaResponseDTO resposta = turmaService.updateTurma(1L, new TurmaRequestDTO("Novo", null));

        assertEquals("Novo", resposta.nome());
        assertNull(resposta.professor());
    }

    @Test
    void deleteTurma_comAlunos_lancaConflito() {
        Turma turma = turma(1L, "6º Ano A");
        turma.getAlunos().add(aluno(1L, 8));
        when(turmaRepository.findById(1L)).thenReturn(Optional.of(turma));

        assertThrows(ConflictException.class, () -> turmaService.deleteTurma(1L));
        verify(turmaRepository, never()).delete(any());
    }

    @Test
    void deleteTurma_semAlunos_remove() {
        Turma turma = turma(1L, "6º Ano A");
        when(turmaRepository.findById(1L)).thenReturn(Optional.of(turma));

        turmaService.deleteTurma(1L);

        verify(turmaRepository).delete(turma);
    }

    @Test
    void calcularMediaTurma_devolveMediaDosAlunos() {
        Turma turma = turma(1L, "6º Ano A");
        turma.getAlunos().add(aluno(1L, 8));
        turma.getAlunos().add(aluno(2L, 6));
        when(turmaRepository.findById(1L)).thenReturn(Optional.of(turma));

        assertEquals(7.0, turmaService.calcularMediaTurma(1L));
    }

    @Test
    void calcularMediaTurma_semAlunos_devolveZero() {
        when(turmaRepository.findById(1L)).thenReturn(Optional.of(turma(1L, "6º Ano A")));

        assertEquals(0.0, turmaService.calcularMediaTurma(1L));
    }

    @Test
    void searchAlunoTurma_alunoForaDaTurma_lancaNaoEncontrado() {
        Turma turma = turma(1L, "6º Ano A");
        turma.getAlunos().add(aluno(1L, 8));
        when(turmaRepository.findById(1L)).thenReturn(Optional.of(turma));

        assertThrows(ResourceNotFoundException.class, () -> turmaService.searchAlunoTurma(1L, 50L));
        assertEquals(1L, turmaService.searchAlunoTurma(1L, 1L).id());
    }
}