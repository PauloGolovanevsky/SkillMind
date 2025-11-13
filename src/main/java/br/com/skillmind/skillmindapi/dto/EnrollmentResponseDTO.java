package br.com.skillmind.skillmindapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentResponseDTO {

    private Long id;
    private Long userId;
    private String userName;
    private Long learningPathId;
    private String learningPathTitle;
    private LocalDateTime enrollmentDate;
    private Integer progressPercentage;
    private String status;
    private LocalDateTime completionDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}