package co.ue.edu.presupuesto.interfaces;

import java.util.List;
import co.ue.edu.presupuesto.entities.PresupuestoSemanalEntitie;

public interface PresupuestoSemanalI {
    List<PresupuestoSemanalEntitie> listar(Long usId);

    PresupuestoSemanalEntitie buscar(Long usId, Long id);

    PresupuestoSemanalEntitie crear(Long usId, PresupuestoSemanalEntitie datos);

    PresupuestoSemanalEntitie actualizar(Long usId, Long id, PresupuestoSemanalEntitie datos);

    void eliminar(Long usId, Long id);
}

