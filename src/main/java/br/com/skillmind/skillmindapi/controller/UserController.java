package br.com.skillmind.skillmindapi.controller;

import br.com.skillmind.skillmindapi.dto.UserRequestDTO;
import br.com.skillmind.skillmindapi.dto.UserResponseDTO;
import br.com.skillmind.skillmindapi.mapper.UserMapper;
import br.com.skillmind.skillmindapi.model.User;
import br.com.skillmind.skillmindapi.service.UserService;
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
@RequestMapping("/api/users")
@Tag(name = "Usuários", description = "Gerenciamento de usuários da plataforma")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;

    @Operation(summary = "Criar novo usuário", description = "Cadastra um novo usuário na plataforma")
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        User user = userMapper.toEntity(userRequestDTO);

        // Criar usuário via Service
        User createdUser = userService.createUser(user);

        UserResponseDTO responseDTO = userMapper.toResponseDTO(createdUser);

        // Retornar 201 Created
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(summary = "Listar todos os usuários", description = "Retorna lista de todos os usuários cadastrados")
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        List<User> users = userService.getAllUsers();

        // Converter lista de Entities em lista de DTOs
        List<UserResponseDTO> responseDTOs = users.stream()
                .map(userMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Buscar usuário por ID", description = "Retorna um usuário específico pelo ID")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        UserResponseDTO responseDTO = userMapper.toResponseDTO(user);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Buscar usuário por email", description = "Retorna um usuário específico pelo email")
    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponseDTO> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        UserResponseDTO responseDTO = userMapper.toResponseDTO(user);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Buscar usuários por nome", description = "Busca usuários cujo nome contenha o texto informado")
    @GetMapping("/search")
    public ResponseEntity<List<UserResponseDTO>> searchUsersByName(@RequestParam String name) {
        List<User> users = userService.searchUsersByName(name);

        List<UserResponseDTO> responseDTOs = users.stream()
                .map(userMapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Atualizar usuário", description = "Atualiza os dados de um usuário existente")
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDTO userRequestDTO) {

        User userDetails = userMapper.toEntity(userRequestDTO);

        // Atualizar via Service
        User updatedUser = userService.updateUser(id, userDetails);

        UserResponseDTO responseDTO = userMapper.toResponseDTO(updatedUser);

        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Deletar usuário", description = "Remove um usuário do sistema")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    @Operation(summary = "Contar usuários", description = "Retorna o total de usuários cadastrados")
    @GetMapping("/count")
    public ResponseEntity<Long> countUsers() {
        long count = userService.countUsers();
        return ResponseEntity.ok(count);
    }
}