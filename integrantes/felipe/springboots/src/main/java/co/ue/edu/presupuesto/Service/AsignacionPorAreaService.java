package co.ue.edu.presupuesto.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import co.ue.edu.presupuesto.entities.AsignacionPorAreaEntitie;
import co.ue.edu.presupuesto.interfaces.AsignacionPorAreaI;
import co.ue.edu.presupuesto.Repository.AsignacionPorAreaRepository;

@Service
@Transactional
public class AsignacionPorAreaService implements AsignacionPorAreaI {
    private final AsignacionPorAreaRepository repository;

    public AsignacionPorAreaService(AsignacionPorAreaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<AsignacionPorAreaEntitie> listar(Long usId) {
        return repository.listar(usId);
    }

    @Override
    public AsignacionPorAreaEntitie buscar(Long usId, Long id) {
        return repository.buscar(usId, id);
    }

    @Override
    public AsignacionPorAreaEntitie crear(Long usId, AsignacionPorAreaEntitie datos) {
        return repository.crear(usId, datos);
    }

    @Override
    public AsignacionPorAreaEntitie actualizar(Long usId, Long id, AsignacionPorAreaEntitie datos) {
        return repository.actualizar(usId, id, datos);
    }

    @Override
    public void eliminar(Long usId, Long id) {
        repository.eliminar(usId, id);
    }
}
