package co.ue.edu.presupuesto.Repository;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;
import co.ue.edu.presupuesto.entities.FranjaDeDisponibilidadEntitie;
import co.ue.edu.presupuesto.interfaces.FranjaDeDisponibilidadI;
import co.ue.edu.presupuesto.jpa.FranjaDeDisponibilidadJpa;

@Repository
public class FranjaDeDisponibilidadRepository implements FranjaDeDisponibilidadI {
    private final FranjaDeDisponibilidadJpa jpa;

    public FranjaDeDisponibilidadRepository(FranjaDeDisponibilidadJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<FranjaDeDisponibilidadEntitie> listar(Long usId) {
        return jpa.findByUsIdOrderByFranjaId(usId);
    }

    @Override
    public FranjaDeDisponibilidadEntitie buscar(Long usId, Long id) {
        return jpa.findByFranjaIdAndUsId(id, usId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Override
    public FranjaDeDisponibilidadEntitie crear(Long usId, FranjaDeDisponibilidadEntitie datos) {
        if (jpa.contarUsuario(usId) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario inexistente");
        }
        datos.setUsId(usId);
        return jpa.saveAndFlush(datos);
    }

    @Override
    public FranjaDeDisponibilidadEntitie actualizar(Long usId, Long id, FranjaDeDisponibilidadEntitie datos) {
        var actual = buscar(usId, id);
        actual.setDiaSemana(datos.getDiaSemana());
        actual.setHoraInicio(datos.getHoraInicio());
        actual.setHoraFin(datos.getHoraFin());
        return jpa.saveAndFlush(actual);
    }

    @Override
    public void eliminar(Long usId, Long id) {
        jpa.delete(buscar(usId, id));
        jpa.flush();
    }
}
