package br.com.skillmind.skillmindapi.mapper;

import br.com.skillmind.skillmindapi.dto.UserRequestDTO;
import br.com.skillmind.skillmindapi.dto.UserResponseDTO;
import br.com.skillmind.skillmindapi.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Entity (para criar/atualizar)
    public User toEntity(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setProfessionalGoal(dto.getProfessionalGoal());
        return user;
    }

    public UserResponseDTO toResponseDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setProfessionalGoal(user.getProfessionalGoal());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());
        return dto;
    }

    public void updateEntityFromDTO(UserRequestDTO dto, User user) {
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setProfessionalGoal(dto.getProfessionalGoal());
    }
}