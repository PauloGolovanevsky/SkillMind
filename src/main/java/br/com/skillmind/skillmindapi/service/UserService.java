package br.com.skillmind.skillmindapi.service;

import br.com.skillmind.skillmindapi.exception.BusinessException;
import br.com.skillmind.skillmindapi.exception.ResourceNotFoundException;
import br.com.skillmind.skillmindapi.model.User;
import br.com.skillmind.skillmindapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // CREATE - Criar novo usuário
    public User createUser(User user) {
        // Validar se email já existe
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new BusinessException("Email já cadastrado: " + user.getEmail());
        }

        return userRepository.save(user);
    }

    // READ ALL - Buscar todos os usuários
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // READ BY ID - Buscar usuário por ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
    }

    // READ BY EMAIL - Buscar usuário por email
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }

    //Buscar usuários por nome
    public List<User> searchUsersByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    //Atualizar usuário
    public User updateUser(Long id, User userDetails) {
        // Buscar usuário existente
        User user = getUserById(id);

        // Validar se email está sendo alterado para um já existente
        if (!user.getEmail().equals(userDetails.getEmail()) &&
                userRepository.existsByEmail(userDetails.getEmail())) {
            throw new BusinessException("Email já cadastrado: " + userDetails.getEmail());
        }

        // Atualizar campos
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setPhone(userDetails.getPhone());
        user.setProfessionalGoal(userDetails.getProfessionalGoal());

        return userRepository.save(user);
    }

    //Deletar usuário
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }

    //Contar total de usuários
    public long countUsers() {
        return userRepository.count();
    }
}