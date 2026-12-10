package co.ue.edu.presupuesto.interfaces;

import java.util.List;
import co.ue.edu.presupuesto.entities.PerfilDeUsuarioEntitie;

public interface PerfilDeUsuarioI {
    List<PerfilDeUsuarioEntitie> listar();

    PerfilDeUsuarioEntitie buscar(Long id);

    PerfilDeUsuarioEntitie crear(PerfilDeUsuarioEntitie datos);

    PerfilDeUsuarioEntitie actualizar(Long id, PerfilDeUsuarioEntitie datos);

    void eliminar(Long id);
}
