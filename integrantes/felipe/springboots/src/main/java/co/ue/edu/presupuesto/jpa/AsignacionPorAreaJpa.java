package co.ue.edu.presupuesto.jpa;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import co.ue.edu.presupuesto.entities.AsignacionPorAreaEntitie;

public interface AsignacionPorAreaJpa extends JpaRepository<AsignacionPorAreaEntitie, Long> {
    @Query(value = """
            SELECT a.* FROM asignacion_area a
            JOIN presupuesto_semanal p ON p.presupuesto_id = a.presupuesto_id
            JOIN area_tiempo t ON t.area_id = a.area_id
            WHERE p.us_id = ?1 AND t.us_id = ?1 ORDER BY a.asignacion_id
            """, nativeQuery = true)
    List<AsignacionPorAreaEntitie> listarPorUsuario(Long usId);

    @Query(value = """
            SELECT a.* FROM asignacion_area a
            JOIN presupuesto_semanal p ON p.presupuesto_id = a.presupuesto_id
            JOIN area_tiempo t ON t.area_id = a.area_id
            WHERE p.us_id = ?1 AND t.us_id = ?1 AND a.asignacion_id = ?2
            """, nativeQuery = true)
    Optional<AsignacionPorAreaEntitie> buscarPorUsuario(Long usId, Long id);

    @Query(value = """
            SELECT COUNT(*) FROM presupuesto_semanal p JOIN area_tiempo t ON t.us_id = p.us_id
            WHERE p.us_id = ?1 AND p.presupuesto_id = ?2 AND t.area_id = ?3
            """, nativeQuery = true)
    long contarReferencias(Long usId, Long presupuestoId, Long areaId);
}
