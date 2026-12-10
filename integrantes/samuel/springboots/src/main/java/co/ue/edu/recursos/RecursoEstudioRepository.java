package co.ue.edu.recursos;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class RecursoEstudioRepository implements RecursoEstudioI {
    private final RecursoEstudioJpa jpa;

    public RecursoEstudioRepository(RecursoEstudioJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<RecursoEstudioEntitie> listar(Long materiaId) {
        return jpa.findByMateriaId(materiaId);
    }

    @Override
    public Optional<RecursoEstudioEntitie> buscar(Long materiaId, Long id) {
        return jpa.findByIdAndMateriaId(id, materiaId);
    }

    @Override
    public RecursoEstudioEntitie guardar(RecursoEstudioEntitie dato) {
        return jpa.saveAndFlush(dato);
    }

    @Override
    public Optional<RecursoEstudioEntitie> actualizar(Long materiaId, Long id, RecursoEstudioEntitie datos) {
        Optional<RecursoEstudioEntitie> resultado = buscar(materiaId, id);
        if (resultado.isEmpty()) {
            return Optional.empty();
        }
        RecursoEstudioEntitie guardado = resultado.get();
        guardado.setTitulo(datos.getTitulo());
        guardado.setUbicacion(datos.getUbicacion());
        return Optional.of(jpa.saveAndFlush(guardado));
    }

    @Override
    public boolean eliminar(Long materiaId, Long id) {
        Optional<RecursoEstudioEntitie> resultado = buscar(materiaId, id);
        if (resultado.isEmpty()) {
            return false;
        }
        jpa.delete(resultado.get());
        jpa.flush();
        return true;
    }
}
