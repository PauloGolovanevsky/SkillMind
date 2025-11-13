package br.com.skillmind.skillmindapi.controller;

import br.com.skillmind.skillmindapi.dto.LearningPathRequestDTO;
import br.com.skillmind.skillmindapi.dto.LearningPathResponseDTO;
import br.com.skillmind.skillmindapi.mapper.LearningPathMapper;
import br.com.skillmind.skillmindapi.model.LearningPath;
import br.com.skillmind.skillmindapi.service.LearningPathService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/learning-paths")
@Tag(name = "Trilhas de Aprendizado", description = "Gerenciamento de trilhas de upskilling/reskilling")
public class LearningPathController {

    @Autowired
    private LearningPathService learningPathService;

    @Autowired
    private LearningPathMapper learningPathMapper;

    @Operation(summary = "Criar nova trilha", description = "Cadastra uma nova trilha de aprendizado")
    @PostMapping
    public ResponseEntity<LearningPathResponseDTO> createLearningPath(
            @Valid @RequestBody LearningPathRequestDTO requestDTO) {

        LearningPath learningPath = learningPathMapper.toEntity(requestDTO);
        LearningPath createdPath = learningPathService.createLearningPath(learningPath);
        LearningPathResponseDTO responseDTO = learningPathMapper.toResponseDTO(createdPath);

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(summary = "Listar todas as trilhas", description = "Retorna lista de todas as trilhas")
    @GetMapping
    public ResponseEntity<List<LearningPathResponseDTO>> getAllLearningPaths() {
        List<LearningPath> paths = learningPathService.getAllLearningPaths();

        List<LearningPathResponseDTO> responseDTOs = paths.stream()
                .map(learningPathMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Listar trilhas ativas", description = "Retorna apenas trilhas ativas/disponíveis")
    @GetMapping("/active")
    public ResponseEntity<List<LearningPathResponseDTO>> getActiveLearningPaths() {
        List<LearningPath> paths = learningPathService.getActiveLearningPaths();

        List<LearningPathResponseDTO> responseDTOs = paths.stream()
                .map(learningPathMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Buscar trilha por ID", description = "Retorna uma trilha específica pelo ID")
    @GetMapping("/{id}")
    public ResponseEntity<LearningPathResponseDTO> getLearningPathById(@PathVariable Long id) {
        LearningPath learningPath = learningPathService.getLearningPathById(id);
        LearningPathResponseDTO responseDTO = learningPathMapper.toResponseDTO(learningPath);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Buscar trilhas por categoria", description = "Retorna trilhas de uma categoria específica")
    @GetMapping("/category/{category}")
    public ResponseEntity<List<LearningPathResponseDTO>> getLearningPathsByCategory(
            @PathVariable String category) {

        List<LearningPath> paths = learningPathService.getLearningPathsByCategory(category);

        List<LearningPathResponseDTO> responseDTOs = paths.stream()
                .map(learningPathMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Buscar trilhas por nível", description = "Retorna trilhas de um nível específico")
    @GetMapping("/level/{level}")
    public ResponseEntity<List<LearningPathResponseDTO>> getLearningPathsByLevel(@PathVariable String level) {
        List<LearningPath> paths = learningPathService.getLearningPathsByLevel(level);

        List<LearningPathResponseDTO> responseDTOs = paths.stream()
                .map(learningPathMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Buscar trilhas por título", description = "Busca trilhas cujo título contenha o texto informado")
    @GetMapping("/search")
    public ResponseEntity<List<LearningPathResponseDTO>> searchLearningPathsByTitle(
            @RequestParam String title) {

        List<LearningPath> paths = learningPathService.searchLearningPathsByTitle(title);

        List<LearningPathResponseDTO> responseDTOs = paths.stream()
                .map(learningPathMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Atualizar trilha", description = "Atualiza os dados de uma trilha existente")
    @PutMapping("/{id}")
    public ResponseEntity<LearningPathResponseDTO> updateLearningPath(
            @PathVariable Long id,
            @Valid @RequestBody LearningPathRequestDTO requestDTO) {

        LearningPath pathDetails = learningPathMapper.toEntity(requestDTO);
        LearningPath updatedPath = learningPathService.updateLearningPath(id, pathDetails);
        LearningPathResponseDTO responseDTO = learningPathMapper.toResponseDTO(updatedPath);

        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Desativar trilha", description = "Marca trilha como inativa (soft delete)")
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<LearningPathResponseDTO> deactivateLearningPath(@PathVariable Long id) {
        LearningPath deactivatedPath = learningPathService.deactivateLearningPath(id);
        LearningPathResponseDTO responseDTO = learningPathMapper.toResponseDTO(deactivatedPath);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Ativar trilha", description = "Marca trilha como ativa novamente")
    @PatchMapping("/{id}/activate")
    public ResponseEntity<LearningPathResponseDTO> activateLearningPath(@PathVariable Long id) {
        LearningPath activatedPath = learningPathService.activateLearningPath(id);
        LearningPathResponseDTO responseDTO = learningPathMapper.toResponseDTO(activatedPath);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Deletar trilha", description = "Remove permanentemente uma trilha do sistema")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLearningPath(@PathVariable Long id) {
        learningPathService.deleteLearningPath(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Contar trilhas ativas", description = "Retorna o total de trilhas ativas")
    @GetMapping("/count")
    public ResponseEntity<Long> countActiveLearningPaths() {
        long count = learningPathService.countActiveLearningPaths();
        return ResponseEntity.ok(count);
    }
}