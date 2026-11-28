package projeto_prog_ii.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import projeto_prog_ii.dto.AlunoResponseDTO;
import projeto_prog_ii.dto.TurmaRequestDTO;
import projeto_prog_ii.dto.TurmaResponseDTO;
import projeto_prog_ii.service.TurmaService;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaService turmaService;

    @PostMapping
    public ResponseEntity<TurmaResponseDTO> createTurma(@Valid @RequestBody TurmaRequestDTO request) {
        TurmaResponseDTO nova = turmaService.createTurma(request);
        return ResponseEntity.created(URI.create("/turmas/" + nova.id())).body(nova);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurmaResponseDTO> getTurma(@PathVariable Long id) {
        return ResponseEntity.ok(turmaService.getTurma(id));
    }

    @GetMapping
    public ResponseEntity<List<TurmaResponseDTO>> getTurmas() {
        return ResponseEntity.ok(turmaService.getTurmas());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurmaResponseDTO> updateTurma(@PathVariable Long id,
                                                        @Valid @RequestBody TurmaRequestDTO request) {
        return ResponseEntity.ok(turmaService.updateTurma(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTurma(@PathVariable Long id) {
        turmaService.deleteTurma(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/media")
    public ResponseEntity<Double> calcularMediaTurma(@PathVariable Long id) {
        return ResponseEntity.ok(turmaService.calcularMediaTurma(id));
    }

    @GetMapping("/{turmaId}/alunos/{alunoId}")
    public ResponseEntity<AlunoResponseDTO> searchAlunoTurma(@PathVariable Long turmaId,
                                                             @PathVariable Long alunoId) {
        return ResponseEntity.ok(turmaService.searchAlunoTurma(turmaId, alunoId));
    }
}