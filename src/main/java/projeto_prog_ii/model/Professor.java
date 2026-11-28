package projeto_prog_ii.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "professores")
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank(message = "O nome não pode estar vazio.")
    private String nome;

    private String materia;

    @Min(value = 20, message = "A idade mínima é 20.")
    @Max(value = 70, message = "A idade máxima é 70.")
    private int idade;

    @OneToMany(mappedBy = "professor")
    private List<Turma> turmas = new ArrayList<>();
}