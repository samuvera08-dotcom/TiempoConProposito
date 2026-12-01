package co.ue.edu.presupuesto.Repository;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;
import co.ue.edu.presupuesto.entities.AreaTiempoEntitie;
import co.ue.edu.presupuesto.interfaces.AreaTiempoI;
import co.ue.edu.presupuesto.jpa.AreaTiempoJpa;

@Repository
public class AreaTiempoRepository implements AreaTiempoI {
    private final AreaTiempoJpa jpa;

    public AreaTiempoRepository(AreaTiempoJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<AreaTiempoEntitie> listar(Long usId) {
        return jpa.findByUsIdOrderByAreaId(usId);
    }

    @Override
    public AreaTiempoEntitie buscar(Long usId, Long id) {
        return jpa.findByAreaIdAndUsId(id, usId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Override
    public AreaTiempoEntitie crear(Long usId, AreaTiempoEntitie datos) {
        if (jpa.contarUsuario(usId) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario inexistente");
        }
        datos.setUsId(usId);
        return jpa.saveAndFlush(datos);
    }

    @Override
    public AreaTiempoEntitie actualizar(Long usId, Long id, AreaTiempoEntitie datos) {
        var actual = buscar(usId, id);
        actual.setNombre(datos.getNombre());
        return jpa.saveAndFlush(actual);
    }

    @Override
    public void eliminar(Long usId, Long id) {
        jpa.delete(buscar(usId, id));
        jpa.flush();
    }
}

