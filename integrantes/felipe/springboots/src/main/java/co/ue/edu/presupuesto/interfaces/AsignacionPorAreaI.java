package co.ue.edu.presupuesto.interfaces;

import java.util.List;
import co.ue.edu.presupuesto.entities.AsignacionPorAreaEntitie;

public interface AsignacionPorAreaI {
    List<AsignacionPorAreaEntitie> listar(Long usId);

    AsignacionPorAreaEntitie buscar(Long usId, Long id);

    AsignacionPorAreaEntitie crear(Long usId, AsignacionPorAreaEntitie datos);

    AsignacionPorAreaEntitie actualizar(Long usId, Long id, AsignacionPorAreaEntitie datos);

    void eliminar(Long usId, Long id);
}
