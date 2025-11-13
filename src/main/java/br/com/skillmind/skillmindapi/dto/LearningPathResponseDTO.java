package br.com.skillmind.skillmindapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LearningPathResponseDTO {

    private Long id;
    private String title;
    private String description;
    private String category;
    private Integer durationHours;
    private String level;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
