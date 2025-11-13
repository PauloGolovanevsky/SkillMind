package br.com.skillmind.skillmindapi.mapper;

import br.com.skillmind.skillmindapi.dto.LearningPathRequestDTO;
import br.com.skillmind.skillmindapi.dto.LearningPathResponseDTO;
import br.com.skillmind.skillmindapi.model.LearningPath;
import org.springframework.stereotype.Component;

@Component
public class LearningPathMapper {

    public LearningPath toEntity(LearningPathRequestDTO dto) {
        LearningPath learningPath = new LearningPath();
        learningPath.setTitle(dto.getTitle());
        learningPath.setDescription(dto.getDescription());
        learningPath.setCategory(dto.getCategory());
        learningPath.setDurationHours(dto.getDurationHours());
        learningPath.setLevel(dto.getLevel());
        learningPath.setActive(dto.getActive() != null ? dto.getActive() : true);
        return learningPath;
    }

    public LearningPathResponseDTO toResponseDTO(LearningPath learningPath) {
        LearningPathResponseDTO dto = new LearningPathResponseDTO();
        dto.setId(learningPath.getId());
        dto.setTitle(learningPath.getTitle());
        dto.setDescription(learningPath.getDescription());
        dto.setCategory(learningPath.getCategory());
        dto.setDurationHours(learningPath.getDurationHours());
        dto.setLevel(learningPath.getLevel());
        dto.setActive(learningPath.getActive());
        dto.setCreatedAt(learningPath.getCreatedAt());
        dto.setUpdatedAt(learningPath.getUpdatedAt());
        return dto;
    }

    // Atualizar Entity
    public void updateEntityFromDTO(LearningPathRequestDTO dto, LearningPath learningPath) {
        learningPath.setTitle(dto.getTitle());
        learningPath.setDescription(dto.getDescription());
        learningPath.setCategory(dto.getCategory());
        learningPath.setDurationHours(dto.getDurationHours());
        learningPath.setLevel(dto.getLevel());
        if (dto.getActive() != null) {
            learningPath.setActive(dto.getActive());
        }
    }
}