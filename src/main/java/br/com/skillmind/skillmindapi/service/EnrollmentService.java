package br.com.skillmind.skillmindapi.service;

import br.com.skillmind.skillmindapi.exception.BusinessException;
import br.com.skillmind.skillmindapi.exception.ResourceNotFoundException;
import br.com.skillmind.skillmindapi.model.Enrollment;
import br.com.skillmind.skillmindapi.model.LearningPath;
import br.com.skillmind.skillmindapi.model.User;
import br.com.skillmind.skillmindapi.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private LearningPathService learningPathService;

    // Inscrever usuário em uma trilha
    public Enrollment enrollUser(Long userId, Long learningPathId) {
        // Buscar usuário e trilha (lança exceção se não existir)
        User user = userService.getUserById(userId);
        LearningPath learningPath = learningPathService.getLearningPathById(learningPathId);

        // Validar se trilha está ativa
        if (!learningPath.getActive()) {
            throw new BusinessException("Não é possível se inscrever em uma trilha inativa");
        }

        // Validar se usuário já está inscrito
        if (enrollmentRepository.existsByUserIdAndLearningPathId(userId, learningPathId)) {
            throw new BusinessException("Usuário já inscrito nesta trilha");
        }

        // Criar nova inscrição
        Enrollment enrollment = new Enrollment();
        enrollment.setUser(user);
        enrollment.setLearningPath(learningPath);
        enrollment.setEnrollmentDate(LocalDateTime.now());
        enrollment.setProgressPercentage(0);
        enrollment.setStatus("EM_ANDAMENTO");

        return enrollmentRepository.save(enrollment);
    }

    // Buscar todas as inscrições
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    // Buscar inscrição por ID
    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", "id", id));
    }

    //Buscar todas as inscrições de um usuário
    public List<Enrollment> getEnrollmentsByUserId(Long userId) {
        // Validar se usuário existe
        userService.getUserById(userId);
        return enrollmentRepository.findByUserId(userId);
    }

    // Buscar todas as inscrições de uma trilha
    public List<Enrollment> getEnrollmentsByLearningPathId(Long learningPathId) {
        // Validar se trilha existe
        learningPathService.getLearningPathById(learningPathId);
        return enrollmentRepository.findByLearningPathId(learningPathId);
    }

    //Buscar inscrições de um usuário por status
    public List<Enrollment> getEnrollmentsByUserIdAndStatus(Long userId, String status) {
        // Validar se usuário existe
        userService.getUserById(userId);

        // Validar status
        validateStatus(status);

        return enrollmentRepository.findByUserIdAndStatus(userId, status);
    }

    //Atualizar progresso da inscrição
    public Enrollment updateProgress(Long enrollmentId, Integer progressPercentage) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);

        // Validar progresso (0 a 100)
        if (progressPercentage < 0 || progressPercentage > 100) {
            throw new BusinessException("Progresso deve estar entre 0 e 100");
        }

        // Validar se inscrição não foi cancelada
        if ("CANCELADO".equals(enrollment.getStatus())) {
            throw new BusinessException("Não é possível atualizar progresso de uma inscrição cancelada");
        }

        // Atualizar progresso
        enrollment.setProgressPercentage(progressPercentage);

        // Se chegou a 100%, marcar como concluído
        if (progressPercentage == 100 && !"CONCLUIDO".equals(enrollment.getStatus())) {
            enrollment.setStatus("CONCLUIDO");
            enrollment.setCompletionDate(LocalDateTime.now());
        }

        return enrollmentRepository.save(enrollment);
    }

    // Marcar inscrição como concluída
    public Enrollment completeEnrollment(Long enrollmentId) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);

        // Validar se já está concluída
        if ("CONCLUIDO".equals(enrollment.getStatus())) {
            throw new BusinessException("Esta inscrição já está concluída");
        }

        // Validar se foi cancelada
        if ("CANCELADO".equals(enrollment.getStatus())) {
            throw new BusinessException("Não é possível concluir uma inscrição cancelada");
        }

        enrollment.setStatus("CONCLUIDO");
        enrollment.setProgressPercentage(100);
        enrollment.setCompletionDate(LocalDateTime.now());

        return enrollmentRepository.save(enrollment);
    }

    //Cancelar inscrição
    public Enrollment cancelEnrollment(Long enrollmentId) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);

        // Validar se já foi concluída
        if ("CONCLUIDO".equals(enrollment.getStatus())) {
            throw new BusinessException("Não é possível cancelar uma inscrição já concluída");
        }

        // Validar se já está cancelada
        if ("CANCELADO".equals(enrollment.getStatus())) {
            throw new BusinessException("Esta inscrição já está cancelada");
        }

        enrollment.setStatus("CANCELADO");

        return enrollmentRepository.save(enrollment);
    }

    // Atualizar inscrição completa
    public Enrollment updateEnrollment(Long id, Enrollment enrollmentDetails) {
        Enrollment enrollment = getEnrollmentById(id);

        // Validar progresso
        if (enrollmentDetails.getProgressPercentage() < 0 ||
                enrollmentDetails.getProgressPercentage() > 100) {
            throw new BusinessException("Progresso deve estar entre 0 e 100");
        }

        // Validar status
        validateStatus(enrollmentDetails.getStatus());

        enrollment.setProgressPercentage(enrollmentDetails.getProgressPercentage());
        enrollment.setStatus(enrollmentDetails.getStatus());

        if ("CONCLUIDO".equals(enrollmentDetails.getStatus()) &&
                enrollment.getCompletionDate() == null) {
            enrollment.setCompletionDate(LocalDateTime.now());
        }

        return enrollmentRepository.save(enrollment);
    }

    // Deletar inscrição
    public void deleteEnrollment(Long id) {
        Enrollment enrollment = getEnrollmentById(id);
        enrollmentRepository.delete(enrollment);
    }

    //Contar inscrições de uma trilha
    public long countEnrollmentsByLearningPathId(Long learningPathId) {
        // Validar se trilha existe
        learningPathService.getLearningPathById(learningPathId);
        return enrollmentRepository.countByLearningPathId(learningPathId);
    }

    //Validar status
    private void validateStatus(String status) {
        if (!"EM_ANDAMENTO".equals(status) &&
                !"CONCLUIDO".equals(status) &&
                !"CANCELADO".equals(status)) {
            throw new BusinessException(
                    "Status inválido. Use: EM_ANDAMENTO, CONCLUIDO ou CANCELADO"
            );
        }
    }

    //Verificar se usuário está inscrito
    public boolean isUserEnrolled(Long userId, Long learningPathId) {
        return enrollmentRepository.existsByUserIdAndLearningPathId(userId, learningPathId);
    }

    // Buscar inscrição específica
    public Enrollment getEnrollmentByUserAndLearningPath(Long userId, Long learningPathId) {
        return enrollmentRepository.findByUserIdAndLearningPathId(userId, learningPathId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Enrollment",
                        "userId and learningPathId",
                        userId + " and " + learningPathId
                ));
    }
}
