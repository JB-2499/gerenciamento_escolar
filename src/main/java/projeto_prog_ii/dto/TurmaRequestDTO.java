package projeto_prog_ii.dto;

import jakarta.validation.constraints.NotBlank;

public record TurmaRequestDTO(
        @NotBlank(message = "O nome não pode estar vazio.")
        String nome,
        Long professorId) {}