package co.ue.edu.presupuesto.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import co.ue.edu.presupuesto.entities.PerfilDeUsuarioEntitie;
import co.ue.edu.presupuesto.interfaces.PerfilDeUsuarioI;
import co.ue.edu.presupuesto.Repository.PerfilDeUsuarioRepository;

@Service
@Transactional
public class PerfilDeUsuarioService implements PerfilDeUsuarioI {
    private final PerfilDeUsuarioRepository repository;

    public PerfilDeUsuarioService(PerfilDeUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<PerfilDeUsuarioEntitie> listar() {
        return repository.listar();
    }

    @Override
    public PerfilDeUsuarioEntitie buscar(Long id) {
        return repository.buscar(id);
    }

    @Override
    public PerfilDeUsuarioEntitie crear(PerfilDeUsuarioEntitie datos) {
        return repository.crear(datos);
    }

    @Override
    public PerfilDeUsuarioEntitie actualizar(Long id, PerfilDeUsuarioEntitie datos) {
        return repository.actualizar(id, datos);
    }

    @Override
    public void eliminar(Long id) {
        repository.eliminar(id);
    }
}
