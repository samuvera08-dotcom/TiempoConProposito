package co.ue.edu.apuntes;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApunteJpa extends JpaRepository<ApunteEntitie, Long> {
    List<ApunteEntitie> findByMateriaId(Long materiaId);
    Optional<ApunteEntitie> findByIdAndMateriaId(Long id, Long materiaId);
}
