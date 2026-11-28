package projeto_prog_ii.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import projeto_prog_ii.model.Aluno;
import projeto_prog_ii.model.Professor;
import projeto_prog_ii.model.Turma;
import projeto_prog_ii.repository.AlunoRepository;
import projeto_prog_ii.repository.ProfessorRepository;
import projeto_prog_ii.repository.TurmaRepository;


@Component
@RequiredArgsConstructor
public class DadosIniciais implements CommandLineRunner {

    private final ProfessorRepository professorRepository;
    private final TurmaRepository turmaRepository;
    private final AlunoRepository alunoRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (professorRepository.count() > 0 || turmaRepository.count() > 0 || alunoRepository.count() > 0) {
            return;
        }

        Professor ana = professorRepository.save(professor("Ana julia", "Matemática", 38));
        Professor carlos = professorRepository.save(professor("Carlos aluno", "Português", 45));
        Professor marina = professorRepository.save(professor("Marina ", "História", 32));

        Turma turmaA = turmaRepository.save(turma("6º Ano A", ana));
        Turma turmaB = turmaRepository.save(turma("7º Ano B", carlos));
        turmaRepository.save(turma("8º Ano C", null)); // sem professor: serve para demonstrar atribuirProfessor
        turmaRepository.save(turma("9º Ano D", marina));

        alunoRepository.save(aluno("João", 11, 8.5, turmaA));
        alunoRepository.save(aluno("Marina", 11, 9.2, turmaA));
        alunoRepository.save(aluno("Luquinha", 12, 7.1, turmaB));
        alunoRepository.save(aluno("Beatriz ", 12, 6.8, turmaB));
        alunoRepository.save(aluno("Carlos professor ", 13, 5.9, null)); // sem turma: serve para demonstrar a matrícula
    }

    private Professor professor(String nome, String materia, int idade) {
        Professor professor = new Professor();
        professor.setNome(nome);
        professor.setMateria(materia);
        professor.setIdade(idade);
        return professor;
    }

    private Turma turma(String nome, Professor professor) {
        Turma turma = new Turma();
        turma.setNome(nome);
        turma.setProfessor(professor);
        return turma;
    }

    private Aluno aluno(String nome, int idade, double media, Turma turma) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setIdade(idade);
        aluno.setEstado(true);
        aluno.setMedia(media);
        aluno.setTurma(turma);
        return aluno;
    }
}