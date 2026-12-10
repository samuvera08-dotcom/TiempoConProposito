package co.ue.edu.apuntes;

import java.util.List;
import java.util.Optional;

public interface ApunteI {
    List<ApunteEntitie> listar(Long materiaId);
    Optional<ApunteEntitie> buscar(Long materiaId, Long id);
    ApunteEntitie guardar(ApunteEntitie dato);
    Optional<ApunteEntitie> actualizar(Long materiaId, Long id, ApunteEntitie datos);
    boolean eliminar(Long materiaId, Long id);
}
