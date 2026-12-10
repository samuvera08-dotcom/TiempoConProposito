package co.ue.edu.evaluaciones;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvaluacionJpa extends JpaRepository<EvaluacionEntitie, Long> {
    List<EvaluacionEntitie> findByMateriaId(Long materiaId);
    Optional<EvaluacionEntitie> findByIdAndMateriaId(Long id, Long materiaId);
}
