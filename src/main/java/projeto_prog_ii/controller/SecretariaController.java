package projeto_prog_ii.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import projeto_prog_ii.dto.MensagemResponseDTO;
import projeto_prog_ii.dto.TurmaResponseDTO;
import projeto_prog_ii.service.SecretariaService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/secretaria")
public class SecretariaController {

    private final SecretariaService secretariaService;

    @PostMapping("/matricular/{turmaId}/{alunoId}")
    public ResponseEntity<TurmaResponseDTO> matricular(
            @PathVariable Long turmaId,
            @PathVariable Long alunoId) {
        return ResponseEntity.ok(secretariaService.matricularAluno(turmaId, alunoId));
    }

    @PostMapping("/transferir/{alunoId}/{origem}/{destino}")
    public ResponseEntity<MensagemResponseDTO> transferir(
            @PathVariable Long alunoId,
            @PathVariable Long origem,
            @PathVariable Long destino) {
        return ResponseEntity.ok(secretariaService.transferirAluno(alunoId, origem, destino));
    }

    @PostMapping("/atribuir-professor/{turmaId}/{professorId}")
    public ResponseEntity<TurmaResponseDTO> atribuirProfessor(
            @PathVariable Long turmaId,
            @PathVariable Long professorId) {
        return ResponseEntity.ok(secretariaService.atribuirProfessor(turmaId, professorId));
    }

    @PostMapping("/trocar-professor/{turmaId}/{professorId}")
    public ResponseEntity<TurmaResponseDTO> trocarProfessor(
            @PathVariable Long turmaId,
            @PathVariable Long professorId) {
        return ResponseEntity.ok(secretariaService.trocarProfessor(turmaId, professorId));
    }

    @PostMapping("/remover-professor/{turmaId}")
    public ResponseEntity<TurmaResponseDTO> removerProfessor(@PathVariable Long turmaId) {
        return ResponseEntity.ok(secretariaService.removerProfessor(turmaId));
    }
}