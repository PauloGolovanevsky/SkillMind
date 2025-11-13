package br.com.skillmind.skillmindapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProgressDTO {

    @NotNull(message = "Progresso é obrigatório")
    @Min(value = 0, message = "Progresso não pode ser negativo")
    @Max(value = 100, message = "Progresso não pode ser maior que 100")
    private Integer progressPercentage;
}