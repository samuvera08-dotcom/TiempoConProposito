package co.ue.edu.presupuesto.Service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import co.ue.edu.presupuesto.entities.FranjaDeDisponibilidadEntitie;
import co.ue.edu.presupuesto.interfaces.FranjaDeDisponibilidadI;
import co.ue.edu.presupuesto.Repository.FranjaDeDisponibilidadRepository;

@Service
@Transactional
public class FranjaDeDisponibilidadService implements FranjaDeDisponibilidadI {
    private final FranjaDeDisponibilidadRepository repository;

    public FranjaDeDisponibilidadService(FranjaDeDisponibilidadRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<FranjaDeDisponibilidadEntitie> listar(Long usId) {
        return repository.listar(usId);
    }

    @Override
    public FranjaDeDisponibilidadEntitie buscar(Long usId, Long id) {
        return repository.buscar(usId, id);
    }

    @Override
    public FranjaDeDisponibilidadEntitie crear(Long usId, FranjaDeDisponibilidadEntitie datos) {
        validarHorario(datos);
        return repository.crear(usId, datos);
    }

    @Override
    public FranjaDeDisponibilidadEntitie actualizar(Long usId, Long id, FranjaDeDisponibilidadEntitie datos) {
        validarHorario(datos);
        return repository.actualizar(usId, id, datos);
    }

    @Override
    public void eliminar(Long usId, Long id) {
        repository.eliminar(usId, id);
    }
    private void validarHorario(FranjaDeDisponibilidadEntitie datos) {
        if (!datos.getHoraFin().isAfter(datos.getHoraInicio())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La hora final debe ser posterior a la inicial");
        }
    }
}
