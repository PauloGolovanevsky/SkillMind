package br.com.skillmind.skillmindapi.controller;

import br.com.skillmind.skillmindapi.dto.EnrollmentRequestDTO;
import br.com.skillmind.skillmindapi.dto.EnrollmentResponseDTO;
import br.com.skillmind.skillmindapi.dto.UpdateProgressDTO;
import br.com.skillmind.skillmindapi.mapper.EnrollmentMapper;
import br.com.skillmind.skillmindapi.model.Enrollment;
import br.com.skillmind.skillmindapi.service.EnrollmentService;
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
@RequestMapping("/api/enrollments")
@Tag(name = "Inscrições", description = "Gerenciamento de inscrições em trilhas de aprendizado")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private EnrollmentMapper enrollmentMapper;

    @Operation(summary = "Criar inscrição", description = "Inscreve um usuário em uma trilha de aprendizado")
    @PostMapping
    public ResponseEntity<EnrollmentResponseDTO> createEnrollment(
            @Valid @RequestBody EnrollmentRequestDTO requestDTO) {

        Enrollment enrollment = enrollmentService.enrollUser(
                requestDTO.getUserId(),
                requestDTO.getLearningPathId()
        );

        EnrollmentResponseDTO responseDTO = enrollmentMapper.toResponseDTO(enrollment);

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(summary = "Listar todas as inscrições", description = "Retorna lista de todas as inscrições")
    @GetMapping
    public ResponseEntity<List<EnrollmentResponseDTO>> getAllEnrollments() {
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();

        List<EnrollmentResponseDTO> responseDTOs = enrollments.stream()
                .map(enrollmentMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Buscar inscrição por ID", description = "Retorna uma inscrição específica pelo ID")
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDTO> getEnrollmentById(@PathVariable Long id) {
        Enrollment enrollment = enrollmentService.getEnrollmentById(id);
        EnrollmentResponseDTO responseDTO = enrollmentMapper.toResponseDTO(enrollment);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Listar inscrições de um usuário", description = "Retorna todas as inscrições de um usuário")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getEnrollmentsByUserId(@PathVariable Long userId) {
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByUserId(userId);

        List<EnrollmentResponseDTO> responseDTOs = enrollments.stream()
                .map(enrollmentMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Listar inscrições de uma trilha", description = "Retorna todos os alunos inscritos em uma trilha")
    @GetMapping("/learning-path/{learningPathId}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getEnrollmentsByLearningPathId(
            @PathVariable Long learningPathId) {

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByLearningPathId(learningPathId);

        List<EnrollmentResponseDTO> responseDTOs = enrollments.stream()
                .map(enrollmentMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Buscar inscrições por status", description = "Retorna inscrições de um usuário filtradas por status")
    @GetMapping("/user/{userId}/status/{status}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getEnrollmentsByUserIdAndStatus(
            @PathVariable Long userId,
            @PathVariable String status) {

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByUserIdAndStatus(userId, status);

        List<EnrollmentResponseDTO> responseDTOs = enrollments.stream()
                .map(enrollmentMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Atualizar progresso", description = "Atualiza o progresso de uma inscrição (0-100%)")
    @PatchMapping("/{id}/progress")
    public ResponseEntity<EnrollmentResponseDTO> updateProgress(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProgressDTO progressDTO) {

        Enrollment updatedEnrollment = enrollmentService.updateProgress(
                id,
                progressDTO.getProgressPercentage()
        );

        EnrollmentResponseDTO responseDTO = enrollmentMapper.toResponseDTO(updatedEnrollment);

        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Marcar como concluído", description = "Marca uma inscrição como concluída")
    @PatchMapping("/{id}/complete")
    public ResponseEntity<EnrollmentResponseDTO> completeEnrollment(@PathVariable Long id) {
        Enrollment completedEnrollment = enrollmentService.completeEnrollment(id);
        EnrollmentResponseDTO responseDTO = enrollmentMapper.toResponseDTO(completedEnrollment);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Cancelar inscrição", description = "Cancela uma inscrição ativa")
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<EnrollmentResponseDTO> cancelEnrollment(@PathVariable Long id) {
        Enrollment cancelledEnrollment = enrollmentService.cancelEnrollment(id);
        EnrollmentResponseDTO responseDTO = enrollmentMapper.toResponseDTO(cancelledEnrollment);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Deletar inscrição", description = "Remove permanentemente uma inscrição")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Contar inscrições de uma trilha", description = "Retorna o número de alunos inscritos em uma trilha")
    @GetMapping("/learning-path/{learningPathId}/count")
    public ResponseEntity<Long> countEnrollmentsByLearningPathId(@PathVariable Long learningPathId) {
        long count = enrollmentService.countEnrollmentsByLearningPathId(learningPathId);
        return ResponseEntity.ok(count);
    }

    @Operation(summary = "Verificar inscrição", description = "Verifica se um usuário está inscrito em uma trilha")
    @GetMapping("/check")
    public ResponseEntity<Boolean> isUserEnrolled(
            @RequestParam Long userId,
            @RequestParam Long learningPathId) {

        boolean isEnrolled = enrollmentService.isUserEnrolled(userId, learningPathId);
        return ResponseEntity.ok(isEnrolled);
    }
}