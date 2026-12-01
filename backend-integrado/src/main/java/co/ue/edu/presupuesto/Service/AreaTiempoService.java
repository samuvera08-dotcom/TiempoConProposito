package co.ue.edu.presupuesto.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import co.ue.edu.presupuesto.entities.AreaTiempoEntitie;
import co.ue.edu.presupuesto.interfaces.AreaTiempoI;
import co.ue.edu.presupuesto.Repository.AreaTiempoRepository;

@Service
@Transactional
public class AreaTiempoService implements AreaTiempoI {
    private final AreaTiempoRepository repository;

    public AreaTiempoService(AreaTiempoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<AreaTiempoEntitie> listar(Long usId) {
        return repository.listar(usId);
    }

    @Override
    public AreaTiempoEntitie buscar(Long usId, Long id) {
        return repository.buscar(usId, id);
    }

    @Override
    public AreaTiempoEntitie crear(Long usId, AreaTiempoEntitie datos) {
        datos.setNombre(datos.getNombre().strip());
        return repository.crear(usId, datos);
    }

    @Override
    public AreaTiempoEntitie actualizar(Long usId, Long id, AreaTiempoEntitie datos) {
        datos.setNombre(datos.getNombre().strip());
        return repository.actualizar(usId, id, datos);
    }

    @Override
    public void eliminar(Long usId, Long id) {
        repository.eliminar(usId, id);
    }
}

