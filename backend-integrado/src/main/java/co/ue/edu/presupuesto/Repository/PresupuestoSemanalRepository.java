package co.ue.edu.presupuesto.Repository;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;
import co.ue.edu.presupuesto.entities.PresupuestoSemanalEntitie;
import co.ue.edu.presupuesto.interfaces.PresupuestoSemanalI;
import co.ue.edu.presupuesto.jpa.PresupuestoSemanalJpa;

@Repository
public class PresupuestoSemanalRepository implements PresupuestoSemanalI {
    private final PresupuestoSemanalJpa jpa;

    public PresupuestoSemanalRepository(PresupuestoSemanalJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<PresupuestoSemanalEntitie> listar(Long usId) {
        return jpa.findByUsIdOrderByPresupuestoId(usId);
    }

    @Override
    public PresupuestoSemanalEntitie buscar(Long usId, Long id) {
        return jpa.findByPresupuestoIdAndUsId(id, usId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Override
    public PresupuestoSemanalEntitie crear(Long usId, PresupuestoSemanalEntitie datos) {
        if (jpa.contarUsuario(usId) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario inexistente");
        }
        datos.setUsId(usId);
        return jpa.saveAndFlush(datos);
    }

    @Override
    public PresupuestoSemanalEntitie actualizar(Long usId, Long id, PresupuestoSemanalEntitie datos) {
        var actual = buscar(usId, id);
        actual.setSemanaInicio(datos.getSemanaInicio());
        actual.setMinutosDisponibles(datos.getMinutosDisponibles());
        return jpa.saveAndFlush(actual);
    }

    @Override
    public void eliminar(Long usId, Long id) {
        jpa.delete(buscar(usId, id));
        jpa.flush();
    }
}

