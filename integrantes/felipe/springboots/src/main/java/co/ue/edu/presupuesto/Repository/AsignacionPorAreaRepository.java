package co.ue.edu.presupuesto.Repository;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;
import co.ue.edu.presupuesto.entities.AsignacionPorAreaEntitie;
import co.ue.edu.presupuesto.interfaces.AsignacionPorAreaI;
import co.ue.edu.presupuesto.jpa.AsignacionPorAreaJpa;

@Repository
public class AsignacionPorAreaRepository implements AsignacionPorAreaI {
    private final AsignacionPorAreaJpa jpa;

    public AsignacionPorAreaRepository(AsignacionPorAreaJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<AsignacionPorAreaEntitie> listar(Long usId) {
        return jpa.listarPorUsuario(usId);
    }

    @Override
    public AsignacionPorAreaEntitie buscar(Long usId, Long id) {
        return jpa.buscarPorUsuario(usId, id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Override
    public AsignacionPorAreaEntitie crear(Long usId, AsignacionPorAreaEntitie datos) {
        validarReferencias(usId, datos);
        return jpa.saveAndFlush(datos);
    }

    @Override
    public AsignacionPorAreaEntitie actualizar(Long usId, Long id, AsignacionPorAreaEntitie datos) {
        var actual = buscar(usId, id);
        validarReferencias(usId, datos);
        actual.setPresupuestoId(datos.getPresupuestoId());
        actual.setAreaId(datos.getAreaId());
        actual.setMinutosPrevistos(datos.getMinutosPrevistos());
        return jpa.saveAndFlush(actual);
    }

    @Override
    public void eliminar(Long usId, Long id) {
        jpa.delete(buscar(usId, id));
        jpa.flush();
    }
    private void validarReferencias(Long usId, AsignacionPorAreaEntitie datos) {
        if (jpa.contarReferencias(usId, datos.getPresupuestoId(), datos.getAreaId()) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Área o presupuesto inexistente para el usuario");
        }
    }
}
