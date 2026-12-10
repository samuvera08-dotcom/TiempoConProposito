package co.ue.edu.presupuesto.jpa;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import co.ue.edu.presupuesto.entities.FranjaDeDisponibilidadEntitie;

public interface FranjaDeDisponibilidadJpa extends JpaRepository<FranjaDeDisponibilidadEntitie, Long> {
    List<FranjaDeDisponibilidadEntitie> findByUsIdOrderByFranjaId(Long usId);

    Optional<FranjaDeDisponibilidadEntitie> findByFranjaIdAndUsId(Long id, Long usId);

    @Query(value = "SELECT COUNT(*) FROM usuario WHERE us_id = ?1", nativeQuery = true)
    long contarUsuario(Long usId);
}
