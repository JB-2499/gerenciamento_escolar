package projeto_prog_ii.matricula.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import projeto_prog_ii.controller.TurmaController;
import projeto_prog_ii.dto.TurmaRequestDTO;
import projeto_prog_ii.dto.TurmaResponseDTO;
import projeto_prog_ii.exception.ResourceNotFoundException;
import projeto_prog_ii.service.TurmaService;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TurmaController.class)
class TurmaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TurmaService turmaService;

    private final TurmaResponseDTO turma = new TurmaResponseDTO(1L, "Turma A", null, 0, List.of());

    @Test
    void createTurma_valida_devolve201ComLocation() throws Exception {
        when(turmaService.createTurma(new TurmaRequestDTO("Turma A", null))).thenReturn(turma);

        mockMvc.perform(post("/turmas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Turma A\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/turmas/1"))
                .andExpect(jsonPath("$.nome").value("Turma A"));
    }

    @Test
    void createTurma_nomeVazio_devolve400() throws Exception {
        mockMvc.perform(post("/turmas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"\"}"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(turmaService);
    }

    @Test
    void getTurma_existente_devolve200() throws Exception {
        when(turmaService.getTurma(1L)).thenReturn(turma);

        mockMvc.perform(get("/turmas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getTurma_inexistente_devolve404() throws Exception {
        when(turmaService.getTurma(99L)).thenThrow(new ResourceNotFoundException("Turma não encontrada (id 99)."));

        mockMvc.perform(get("/turmas/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getTurmas_devolveLista() throws Exception {
        when(turmaService.getTurmas()).thenReturn(List.of(turma));

        mockMvc.perform(get("/turmas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void deleteTurma_devolve204() throws Exception {
        mockMvc.perform(delete("/turmas/1"))
                .andExpect(status().isNoContent());

        verify(turmaService).deleteTurma(1L);
    }
}
