package co.ue.edu.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import co.ue.edu.Entities.EventoEntitie;
import co.ue.edu.Entities.ReglaRepeticionEntitie;
import co.ue.edu.Interfaces.ReglaRepeticionI;
import co.ue.edu.Repository.EventoRepository;
import co.ue.edu.Repository.ReglaRepeticionRepository;
import co.ue.edu.agenda.ReglaRepeticionEntrada;

@Service
@Transactional
public class ReglaRepeticionService implements ReglaRepeticionI {

    private final ReglaRepeticionRepository repository;
    private final EventoRepository eventos;

    public ReglaRepeticionService(ReglaRepeticionRepository repository, EventoRepository eventos) {
        this.repository = repository;
        this.eventos = eventos;
    }

    @Override
    public List<ReglaRepeticionEntitie> listar(Long usId) {
        return repository.listar(usId);
    }

    @Override
    public Optional<ReglaRepeticionEntitie> buscar(Long reglaId, Long usId) {
        return repository.buscar(reglaId, usId);
    }

    @Override
    public ReglaRepeticionEntitie crear(Long usId, ReglaRepeticionEntrada entrada) {
        return guardar(new ReglaRepeticionEntitie(), usId, entrada);
    }

    @Override
    public ReglaRepeticionEntitie editar(Long reglaId, Long usId, ReglaRepeticionEntrada entrada) {
        return guardar(buscarDelUsuario(reglaId, usId), usId, entrada);
    }

    @Override
    public void eliminar(Long reglaId, Long usId) {
        repository.eliminar(buscarDelUsuario(reglaId, usId));
    }

    private ReglaRepeticionEntitie buscarDelUsuario(Long reglaId, Long usId) {
        return buscar(reglaId, usId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Regla de repetición no encontrada"));
    }

    private ReglaRepeticionEntitie guardar(ReglaRepeticionEntitie regla, Long usId, ReglaRepeticionEntrada entrada) {
        EventoEntitie evento = eventos.buscar(entrada.getEvId(), usId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado"));

        regla.setEvento(evento);
        regla.setFrecuencia(entrada.getFrecuencia());
        regla.setIntervalo(entrada.getIntervalo());
        regla.setFechaFin(entrada.getFechaFin());
        try {
            return repository.guardar(regla);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se pudo guardar la regla. Verifica que el evento exista y tenga una sola regla de repetición.", e);
        }
    }
}
