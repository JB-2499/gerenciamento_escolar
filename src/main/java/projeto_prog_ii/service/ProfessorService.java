package projeto_prog_ii.service;

import projeto_prog_ii.dto.ProfessorRequestDTO;
import projeto_prog_ii.dto.ProfessorResponseDTO;
import projeto_prog_ii.model.Professor;

import java.util.List;

public interface ProfessorService {

    ProfessorResponseDTO createProfessor(ProfessorRequestDTO request);

    List<ProfessorResponseDTO> getProfessores();

    ProfessorResponseDTO getProfessorResponse(Long id);

    ProfessorResponseDTO updateProfessor(Long id, ProfessorRequestDTO request);

    void deleteProfessor(Long id);

    Professor getProfessor(Long id);
}