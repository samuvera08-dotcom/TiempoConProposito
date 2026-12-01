package co.ue.edu.presupuesto.interfaces;

import java.util.List;
import co.ue.edu.presupuesto.entities.AreaTiempoEntitie;

public interface AreaTiempoI {
    List<AreaTiempoEntitie> listar(Long usId);

    AreaTiempoEntitie buscar(Long usId, Long id);

    AreaTiempoEntitie crear(Long usId, AreaTiempoEntitie datos);

    AreaTiempoEntitie actualizar(Long usId, Long id, AreaTiempoEntitie datos);

    void eliminar(Long usId, Long id);
}

