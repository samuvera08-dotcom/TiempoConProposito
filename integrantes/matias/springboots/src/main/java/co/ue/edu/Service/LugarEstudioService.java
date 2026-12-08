package co.ue.edu.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import co.ue.edu.Entities.LugarEstudioEntitie;
import co.ue.edu.Interfaces.LugarEstudioI;
import co.ue.edu.Repository.LugarEstudioRepository;
import co.ue.edu.agenda.LugarEstudioEntrada;

@Service
@Transactional
public class LugarEstudioService implements LugarEstudioI {

    private final LugarEstudioRepository repository;

    public LugarEstudioService(LugarEstudioRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<LugarEstudioEntitie> listar(Long usId) {
        return repository.listar(usId);
    }

    @Override
    public Optional<LugarEstudioEntitie> buscar(Long lugarId, Long usId) {
        return repository.buscar(lugarId, usId);
    }

    @Override
    public LugarEstudioEntitie crear(Long usId, LugarEstudioEntrada entrada) {
        LugarEstudioEntitie lugar = new LugarEstudioEntitie();
        lugar.setUsId(usId);
        return guardarDatos(lugar, entrada);
    }

    @Override
    public LugarEstudioEntitie editar(Long lugarId, Long usId, LugarEstudioEntrada entrada) {
        LugarEstudioEntitie lugar = buscarDelUsuario(lugarId, usId);
        return guardarDatos(lugar, entrada);
    }

    @Override
    public void eliminar(Long lugarId, Long usId) {
        LugarEstudioEntitie lugar = buscarDelUsuario(lugarId, usId);
        repository.eliminar(lugar);
    }

    public LugarEstudioEntitie buscarDelUsuario(Long lugarId, Long usId) {
        Optional<LugarEstudioEntitie> lugar = buscar(lugarId, usId);
        if (lugar.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Lugar de estudio no encontrado");
        }
        return lugar.get();
    }

    private LugarEstudioEntitie guardarDatos(LugarEstudioEntitie lugar, LugarEstudioEntrada entrada) {
        lugar.setNombre(entrada.getNombre().strip());
        lugar.setUbicacion(entrada.getUbicacion());
        try {
            return repository.guardar(lugar);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se pudo guardar el lugar de estudio. Revisa que el usuario exista.", e);
        }
    }
}
