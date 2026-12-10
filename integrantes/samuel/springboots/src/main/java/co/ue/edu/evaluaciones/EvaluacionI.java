package co.ue.edu.evaluaciones;

import java.util.List;
import java.util.Optional;

public interface EvaluacionI {
    List<EvaluacionEntitie> listar(Long materiaId);
    Optional<EvaluacionEntitie> buscar(Long materiaId, Long id);
    EvaluacionEntitie guardar(EvaluacionEntitie dato);
    Optional<EvaluacionEntitie> actualizar(Long materiaId, Long id, EvaluacionEntitie datos);
    boolean eliminar(Long materiaId, Long id);
}
