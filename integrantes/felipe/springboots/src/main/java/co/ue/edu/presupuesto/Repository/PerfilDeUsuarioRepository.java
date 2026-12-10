package co.ue.edu.presupuesto.Repository;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;
import co.ue.edu.presupuesto.entities.PerfilDeUsuarioEntitie;
import co.ue.edu.presupuesto.interfaces.PerfilDeUsuarioI;
import co.ue.edu.presupuesto.jpa.PerfilDeUsuarioJpa;

@Repository
public class PerfilDeUsuarioRepository implements PerfilDeUsuarioI {
    private final PerfilDeUsuarioJpa jpa;

    public PerfilDeUsuarioRepository(PerfilDeUsuarioJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<PerfilDeUsuarioEntitie> listar() {
        return jpa.findAllByOrderByUsId();
    }

    @Override
    public PerfilDeUsuarioEntitie buscar(Long id) {
        return jpa.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Override
    public PerfilDeUsuarioEntitie crear(PerfilDeUsuarioEntitie datos) {
        return jpa.saveAndFlush(datos);
    }

    @Override
    public PerfilDeUsuarioEntitie actualizar(Long id, PerfilDeUsuarioEntitie datos) {
        var actual = buscar(id);
        actual.setNombre(datos.getNombre());
        actual.setApellido(datos.getApellido());
        return jpa.saveAndFlush(actual);
    }

    @Override
    public void eliminar(Long id) {
        jpa.delete(buscar(id));
        jpa.flush();
    }
}
