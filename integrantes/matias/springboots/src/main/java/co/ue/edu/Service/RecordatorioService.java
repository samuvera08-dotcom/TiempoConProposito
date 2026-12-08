package co.ue.edu.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import co.ue.edu.Entities.EventoEntitie;
import co.ue.edu.Entities.RecordatorioEntitie;
import co.ue.edu.Interfaces.RecordatorioI;
import co.ue.edu.Repository.EventoRepository;
import co.ue.edu.Repository.RecordatorioRepository;
import co.ue.edu.agenda.RecordatorioEntrada;

@Service
@Transactional
public class RecordatorioService implements RecordatorioI {

    private final RecordatorioRepository repository;
    private final EventoRepository eventos;

    public RecordatorioService(RecordatorioRepository repository, EventoRepository eventos) {
        this.repository = repository;
        this.eventos = eventos;
    }

    @Override
    public List<RecordatorioEntitie> listar(Long usId) {
        return repository.listar(usId);
    }

    @Override
    public Optional<RecordatorioEntitie> buscar(Long recordatorioId, Long usId) {
        return repository.buscar(recordatorioId, usId);
    }

    @Override
    public RecordatorioEntitie crear(Long usId, RecordatorioEntrada entrada) {
        RecordatorioEntitie recordatorio = new RecordatorioEntitie();
        return guardar(recordatorio, usId, entrada);
    }

    @Override
    public RecordatorioEntitie editar(Long recordatorioId, Long usId, RecordatorioEntrada entrada) {
        RecordatorioEntitie recordatorio = buscarDelUsuario(recordatorioId, usId);
        return guardar(recordatorio, usId, entrada);
    }

    @Override
    public void eliminar(Long recordatorioId, Long usId) {
        RecordatorioEntitie recordatorio = buscarDelUsuario(recordatorioId, usId);
        repository.eliminar(recordatorio);
    }

    private RecordatorioEntitie buscarDelUsuario(Long recordatorioId, Long usId) {
        Optional<RecordatorioEntitie> recordatorio = buscar(recordatorioId, usId);
        if (recordatorio.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Recordatorio no encontrado");
        }
        return recordatorio.get();
    }

    private RecordatorioEntitie guardar(RecordatorioEntitie recordatorio, Long usId, RecordatorioEntrada entrada) {
        Optional<EventoEntitie> evento = eventos.buscar(entrada.getEvId(), usId);
        if (evento.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado");
        }
        recordatorio.setEvento(evento.get());
        recordatorio.setMinutosAntes(entrada.getMinutosAntes());
        try {
            return repository.guardar(recordatorio);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se pudo guardar el recordatorio. Revisa el evento y los minutos de aviso.", e);
        }
    }
}
