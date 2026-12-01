package co.ue.edu.presupuesto.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import co.ue.edu.presupuesto.entities.PresupuestoSemanalEntitie;
import co.ue.edu.presupuesto.interfaces.PresupuestoSemanalI;
import co.ue.edu.presupuesto.Repository.PresupuestoSemanalRepository;

@Service
@Transactional
public class PresupuestoSemanalService implements PresupuestoSemanalI {
    private final PresupuestoSemanalRepository repository;

    public PresupuestoSemanalService(PresupuestoSemanalRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<PresupuestoSemanalEntitie> listar(Long usId) {
        return repository.listar(usId);
    }

    @Override
    public PresupuestoSemanalEntitie buscar(Long usId, Long id) {
        return repository.buscar(usId, id);
    }

    @Override
    public PresupuestoSemanalEntitie crear(Long usId, PresupuestoSemanalEntitie datos) {
        return repository.crear(usId, datos);
    }

    @Override
    public PresupuestoSemanalEntitie actualizar(Long usId, Long id, PresupuestoSemanalEntitie datos) {
        return repository.actualizar(usId, id, datos);
    }

    @Override
    public void eliminar(Long usId, Long id) {
        repository.eliminar(usId, id);
    }
}

