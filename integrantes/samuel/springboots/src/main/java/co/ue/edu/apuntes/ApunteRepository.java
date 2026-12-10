package co.ue.edu.apuntes;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class ApunteRepository implements ApunteI {
    private final ApunteJpa jpa;

    public ApunteRepository(ApunteJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<ApunteEntitie> listar(Long materiaId) {
        return jpa.findByMateriaId(materiaId);
    }

    @Override
    public Optional<ApunteEntitie> buscar(Long materiaId, Long id) {
        return jpa.findByIdAndMateriaId(id, materiaId);
    }

    @Override
    public ApunteEntitie guardar(ApunteEntitie dato) {
        return jpa.saveAndFlush(dato);
    }

    @Override
    public Optional<ApunteEntitie> actualizar(Long materiaId, Long id, ApunteEntitie datos) {
        Optional<ApunteEntitie> resultado = buscar(materiaId, id);
        if (resultado.isEmpty()) {
            return Optional.empty();
        }
        ApunteEntitie guardado = resultado.get();
        guardado.setTitulo(datos.getTitulo());
        guardado.setContenido(datos.getContenido());
        return Optional.of(jpa.saveAndFlush(guardado));
    }

    @Override
    public boolean eliminar(Long materiaId, Long id) {
        Optional<ApunteEntitie> resultado = buscar(materiaId, id);
        if (resultado.isEmpty()) {
            return false;
        }
        jpa.delete(resultado.get());
        jpa.flush();
        return true;
    }
}
