package co.ue.edu.recursos;

import java.util.List;
import java.util.Optional;

public interface RecursoEstudioI {
    List<RecursoEstudioEntitie> listar(Long materiaId);
    Optional<RecursoEstudioEntitie> buscar(Long materiaId, Long id);
    RecursoEstudioEntitie guardar(RecursoEstudioEntitie dato);
    Optional<RecursoEstudioEntitie> actualizar(Long materiaId, Long id, RecursoEstudioEntitie datos);
    boolean eliminar(Long materiaId, Long id);
}
