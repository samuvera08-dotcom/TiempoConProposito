package co.ue.edu.recursos;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecursoEstudioJpa extends JpaRepository<RecursoEstudioEntitie, Long> {
    List<RecursoEstudioEntitie> findByMateriaId(Long materiaId);
    Optional<RecursoEstudioEntitie> findByIdAndMateriaId(Long id, Long materiaId);
}
