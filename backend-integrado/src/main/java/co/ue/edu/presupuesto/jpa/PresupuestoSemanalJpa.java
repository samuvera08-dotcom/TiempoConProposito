package co.ue.edu.presupuesto.jpa;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import co.ue.edu.presupuesto.entities.PresupuestoSemanalEntitie;

public interface PresupuestoSemanalJpa extends JpaRepository<PresupuestoSemanalEntitie, Long> {
    List<PresupuestoSemanalEntitie> findByUsIdOrderByPresupuestoId(Long usId);

    Optional<PresupuestoSemanalEntitie> findByPresupuestoIdAndUsId(Long id, Long usId);

    @Query(value = "SELECT COUNT(*) FROM usuario WHERE us_id = ?1", nativeQuery = true)
    long contarUsuario(Long usId);
}

