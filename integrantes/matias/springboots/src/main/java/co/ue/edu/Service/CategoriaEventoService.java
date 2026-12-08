package co.ue.edu.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import co.ue.edu.Entities.CategoriaEventoEntitie;
import co.ue.edu.Interfaces.CategoriaEventoI;
import co.ue.edu.Repository.CategoriaEventoRepository;
import co.ue.edu.agenda.CategoriaEventoEntrada;

@Service
@Transactional
public class CategoriaEventoService implements CategoriaEventoI {

    private final CategoriaEventoRepository repository;

    public CategoriaEventoService(CategoriaEventoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<CategoriaEventoEntitie> listar(Long usId) {
        return repository.listar(usId);
    }

    @Override
    public Optional<CategoriaEventoEntitie> buscar(Long categoriaId, Long usId) {
        return repository.buscar(categoriaId, usId);
    }

    @Override
    public CategoriaEventoEntitie crear(Long usId, CategoriaEventoEntrada entrada) {
        CategoriaEventoEntitie categoria = new CategoriaEventoEntitie();
        categoria.setUsId(usId);
        return guardarNombre(categoria, entrada);
    }

    @Override
    public CategoriaEventoEntitie editar(Long categoriaId, Long usId, CategoriaEventoEntrada entrada) {
        CategoriaEventoEntitie categoria = buscarDelUsuario(categoriaId, usId);
        return guardarNombre(categoria, entrada);
    }

    @Override
    public void eliminar(Long categoriaId, Long usId) {
        CategoriaEventoEntitie categoria = buscarDelUsuario(categoriaId, usId);
        repository.eliminar(categoria);
    }

    public CategoriaEventoEntitie buscarDelUsuario(Long categoriaId, Long usId) {
        Optional<CategoriaEventoEntitie> categoria = buscar(categoriaId, usId);
        if (categoria.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria de evento no encontrada");
        }
        return categoria.get();
    }

    private CategoriaEventoEntitie guardarNombre(CategoriaEventoEntitie categoria, CategoriaEventoEntrada entrada) {
        categoria.setNombre(entrada.getNombre().strip());
        try {
            return repository.guardar(categoria);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Revisa que el usuario exista y que el nombre de la categoria no este repetido", e);
        }
    }
}
