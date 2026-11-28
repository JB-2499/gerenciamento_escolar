package projeto_prog_ii.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import projeto_prog_ii.dto.ProfessorRequestDTO;
import projeto_prog_ii.dto.ProfessorResponseDTO;
import projeto_prog_ii.service.ProfessorService;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorService professorService;

    @PostMapping
    public ResponseEntity<ProfessorResponseDTO> createProfessor(@Valid @RequestBody ProfessorRequestDTO request) {
        ProfessorResponseDTO novo = professorService.createProfessor(request);
        return ResponseEntity.created(URI.create("/professores/" + novo.id())).body(novo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponseDTO> getProfessor(@PathVariable Long id) {
        return ResponseEntity.ok(professorService.getProfessorResponse(id));
    }

    @GetMapping
    public ResponseEntity<List<ProfessorResponseDTO>> getProfessores() {
        return ResponseEntity.ok(professorService.getProfessores());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfessorResponseDTO> updateProfessor(@PathVariable Long id,
                                                                @Valid @RequestBody ProfessorRequestDTO request) {
        return ResponseEntity.ok(professorService.updateProfessor(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfessor(@PathVariable Long id) {
        professorService.deleteProfessor(id);
        return ResponseEntity.noContent().build();
    }
}