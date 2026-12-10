package co.ue.edu.evaluaciones;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class EvaluacionRepository implements EvaluacionI {
    private final EvaluacionJpa jpa;

    public EvaluacionRepository(EvaluacionJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<EvaluacionEntitie> listar(Long materiaId) {
        return jpa.findByMateriaId(materiaId);
    }

    @Override
    public Optional<EvaluacionEntitie> buscar(Long materiaId, Long id) {
        return jpa.findByIdAndMateriaId(id, materiaId);
    }

    @Override
    public EvaluacionEntitie guardar(EvaluacionEntitie dato) {
        return jpa.saveAndFlush(dato);
    }

    @Override
    public Optional<EvaluacionEntitie> actualizar(Long materiaId, Long id, EvaluacionEntitie datos) {
        Optional<EvaluacionEntitie> resultado = buscar(materiaId, id);
        if (resultado.isEmpty()) {
            return Optional.empty();
        }
        EvaluacionEntitie guardado = resultado.get();
        guardado.setTitulo(datos.getTitulo());
        guardado.setFecha(datos.getFecha());
        guardado.setDescripcion(datos.getDescripcion());
        return Optional.of(jpa.saveAndFlush(guardado));
    }

    @Override
    public boolean eliminar(Long materiaId, Long id) {
        Optional<EvaluacionEntitie> resultado = buscar(materiaId, id);
        if (resultado.isEmpty()) {
            return false;
        }
        jpa.delete(resultado.get());
        jpa.flush();
        return true;
    }
}
