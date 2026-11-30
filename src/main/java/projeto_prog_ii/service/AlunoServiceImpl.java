package projeto_prog_ii.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import projeto_prog_ii.dto.AlunoRequestDTO;
import projeto_prog_ii.dto.AlunoResponseDTO;
import projeto_prog_ii.exception.ResourceNotFoundException;
import projeto_prog_ii.mapper.AlunoMapper;
import projeto_prog_ii.model.Aluno;
import projeto_prog_ii.repository.AlunoRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AlunoServiceImpl implements AlunoService {

    private final AlunoRepository alunoRepository;
    private final AlunoMapper alunoMapper;

    @Override
    @Transactional(readOnly = true)
    public Aluno buscarEntidadePorId(Long id) {
      return alunoRepository.findById(id)
          .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado (id " + id + ")."));
    }

    @Override
    @Transactional
    public AlunoResponseDTO createAluno(AlunoRequestDTO request) {
      Aluno novo = alunoRepository.save(alunoMapper.toEntity(request));
      return alunoMapper.toResponse(novo);
    }

    @Override
    @Transactional(readOnly = true)
    public AlunoResponseDTO getAluno(Long id) {
      return alunoMapper.toResponse(buscarEntidadePorId(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlunoResponseDTO> getAlunos() {
      return alunoRepository.findAll().stream()
          .map(alunoMapper::toResponse)
          .toList();
    }

    @Override
    @Transactional
    public AlunoResponseDTO updateAluno(Long id, AlunoRequestDTO request) {
      Aluno aluno = buscarEntidadePorId(id);

      aluno.setNome(request.nome());
      aluno.setIdade(request.idade());
      aluno.setMedia(request.media());
      aluno.setEstado(request.estado());

      return alunoMapper.toResponse(alunoRepository.save(aluno));
    }

    @Override
    @Transactional
    public void deleteAluno(Long id) {
      alunoRepository.delete(buscarEntidadePorId(id));
    }
}