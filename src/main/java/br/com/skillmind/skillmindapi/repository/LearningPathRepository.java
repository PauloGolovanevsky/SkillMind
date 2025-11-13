package br.com.skillmind.skillmindapi.repository;

import br.com.skillmind.skillmindapi.model.LearningPath;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LearningPathRepository extends JpaRepository<LearningPath, Long> {

    List<LearningPath> findByActiveTrue();

    List<LearningPath> findByCategory(String category);

    List<LearningPath> findByLevel(String level);

    List<LearningPath> findByActiveTrueAndCategory(String category);

    List<LearningPath> findByTitleContainingIgnoreCase(String title);
}