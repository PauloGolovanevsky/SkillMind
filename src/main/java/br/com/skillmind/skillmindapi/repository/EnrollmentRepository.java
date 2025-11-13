package br.com.skillmind.skillmindapi.repository;

import br.com.skillmind.skillmindapi.model.Enrollment;
import br.com.skillmind.skillmindapi.model.LearningPath;
import br.com.skillmind.skillmindapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByUser(User user);

    List<Enrollment> findByUserId(Long userId);

    List<Enrollment> findByLearningPath(LearningPath learningPath);

    List<Enrollment> findByLearningPathId(Long learningPathId);

    List<Enrollment> findByUserIdAndStatus(Long userId, String status);

    boolean existsByUserIdAndLearningPathId(Long userId, Long learningPathId);

    Optional<Enrollment> findByUserIdAndLearningPathId(Long userId, Long learningPathId);

    long countByLearningPathId(Long learningPathId);
}