package co.ue.edu.presupuesto.interfaces;

import java.util.List;
import co.ue.edu.presupuesto.entities.FranjaDeDisponibilidadEntitie;

public interface FranjaDeDisponibilidadI {
    List<FranjaDeDisponibilidadEntitie> listar(Long usId);

    FranjaDeDisponibilidadEntitie buscar(Long usId, Long id);

    FranjaDeDisponibilidadEntitie crear(Long usId, FranjaDeDisponibilidadEntitie datos);

    FranjaDeDisponibilidadEntitie actualizar(Long usId, Long id, FranjaDeDisponibilidadEntitie datos);

    void eliminar(Long usId, Long id);
}
