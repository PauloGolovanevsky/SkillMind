package br.com.skillmind.skillmindapi.service;

import br.com.skillmind.skillmindapi.exception.ResourceNotFoundException;
import br.com.skillmind.skillmindapi.model.LearningPath;
import br.com.skillmind.skillmindapi.repository.LearningPathRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LearningPathService {

    @Autowired
    private LearningPathRepository learningPathRepository;

    // Criar nova trilha
    public LearningPath createLearningPath(LearningPath learningPath) {
        // Por padrão, trilhas são criadas como ativas
        if (learningPath.getActive() == null) {
            learningPath.setActive(true);
        }
        return learningPathRepository.save(learningPath);
    }

    // Buscar todas as trilhas
    public List<LearningPath> getAllLearningPaths() {
        return learningPathRepository.findAll();
    }

    // Buscar apenas trilhas ativas
    public List<LearningPath> getActiveLearningPaths() {
        return learningPathRepository.findByActiveTrue();
    }

    // Buscar trilha por ID
    public LearningPath getLearningPathById(Long id) {
        return learningPathRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LearningPath", "id", id));
    }

    //Buscar trilhas por categoria
    public List<LearningPath> getLearningPathsByCategory(String category) {
        return learningPathRepository.findByCategory(category);
    }

    //Buscar trilhas por nível
    public List<LearningPath> getLearningPathsByLevel(String level) {
        return learningPathRepository.findByLevel(level);
    }

    // Buscar trilhas por título
    public List<LearningPath> searchLearningPathsByTitle(String title) {
        return learningPathRepository.findByTitleContainingIgnoreCase(title);
    }

    //Atualizar trilha
    public LearningPath updateLearningPath(Long id, LearningPath learningPathDetails) {
        LearningPath learningPath = getLearningPathById(id);

        learningPath.setTitle(learningPathDetails.getTitle());
        learningPath.setDescription(learningPathDetails.getDescription());
        learningPath.setCategory(learningPathDetails.getCategory());
        learningPath.setDurationHours(learningPathDetails.getDurationHours());
        learningPath.setLevel(learningPathDetails.getLevel());
        learningPath.setActive(learningPathDetails.getActive());

        return learningPathRepository.save(learningPath);
    }

    // Desativar trilha (não apaga do banco)
    public LearningPath deactivateLearningPath(Long id) {
        LearningPath learningPath = getLearningPathById(id);
        learningPath.setActive(false);
        return learningPathRepository.save(learningPath);
    }

    // Reativar trilha
    public LearningPath activateLearningPath(Long id) {
        LearningPath learningPath = getLearningPathById(id);
        learningPath.setActive(true);
        return learningPathRepository.save(learningPath);
    }

    //Deletar permanentemente
    public void deleteLearningPath(Long id) {
        LearningPath learningPath = getLearningPathById(id);
        learningPathRepository.delete(learningPath);
    }

    // Contar total de trilhas ativas
    public long countActiveLearningPaths() {
        return learningPathRepository.findByActiveTrue().size();
    }
}
