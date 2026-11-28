package projeto_prog_ii.matricula.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import projeto_prog_ii.controller.ProfessorController;
import projeto_prog_ii.dto.ProfessorRequestDTO;
import projeto_prog_ii.dto.ProfessorResponseDTO;
import projeto_prog_ii.exception.ResourceNotFoundException;
import projeto_prog_ii.service.ProfessorService;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProfessorController.class)
class ProfessorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProfessorService professorService;

    private final ProfessorResponseDTO professor = new ProfessorResponseDTO(1L, "Ana", "Matematica", 35);

    @Test
    void createProfessor_valido_devolve201ComLocation() throws Exception {
        when(professorService.createProfessor(new ProfessorRequestDTO("Ana", "Matematica", 35)))
                .thenReturn(professor);

        mockMvc.perform(post("/professores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Ana\",\"materia\":\"Matematica\",\"idade\":35}"))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/professores/1"))
                .andExpect(jsonPath("$.materia").value("Matematica"));
    }

    @Test
    void createProfessor_idadeInvalida_devolve400() throws Exception {
        mockMvc.perform(post("/professores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Ana\",\"materia\":\"Matematica\",\"idade\":10}"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(professorService);
    }

    @Test
    void getProfessor_existente_devolve200() throws Exception {
        when(professorService.getProfessorResponse(1L)).thenReturn(professor);

        mockMvc.perform(get("/professores/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ana"));
    }

    @Test
    void getProfessor_inexistente_devolve404() throws Exception {
        when(professorService.getProfessorResponse(99L))
                .thenThrow(new ResourceNotFoundException("Professor não encontrado (id 99)."));

        mockMvc.perform(get("/professores/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getProfessores_devolveLista() throws Exception {
        when(professorService.getProfessores()).thenReturn(List.of(professor));

        mockMvc.perform(get("/professores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void deleteProfessor_devolve204() throws Exception {
        mockMvc.perform(delete("/professores/1"))
                .andExpect(status().isNoContent());

        verify(professorService).deleteProfessor(1L);
    }
}