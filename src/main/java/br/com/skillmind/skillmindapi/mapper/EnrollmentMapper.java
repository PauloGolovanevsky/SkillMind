package br.com.skillmind.skillmindapi.mapper;

import br.com.skillmind.skillmindapi.dto.EnrollmentResponseDTO;
import br.com.skillmind.skillmindapi.model.Enrollment;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentMapper {
    public EnrollmentResponseDTO toResponseDTO(Enrollment enrollment) {
        EnrollmentResponseDTO dto = new EnrollmentResponseDTO();
        dto.setId(enrollment.getId());
        dto.setUserId(enrollment.getUser().getId());
        dto.setUserName(enrollment.getUser().getName());
        dto.setLearningPathId(enrollment.getLearningPath().getId());
        dto.setLearningPathTitle(enrollment.getLearningPath().getTitle());
        dto.setEnrollmentDate(enrollment.getEnrollmentDate());
        dto.setProgressPercentage(enrollment.getProgressPercentage());
        dto.setStatus(enrollment.getStatus());
        dto.setCompletionDate(enrollment.getCompletionDate());
        dto.setCreatedAt(enrollment.getCreatedAt());
        dto.setUpdatedAt(enrollment.getUpdatedAt());
        return dto;
    }
}