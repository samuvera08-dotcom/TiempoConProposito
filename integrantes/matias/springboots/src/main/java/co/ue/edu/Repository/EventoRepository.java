package co.ue.edu.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import co.ue.edu.Entities.EventoEntitie;
import co.ue.edu.Jpa.EventoJpa;

// Indicamos que esta clase pertenece a la capa Repository
@Repository
public class EventoRepository {

    // Declaramos el Jpa para utilizar sus metodos
    private final EventoJpa jpa;

    // Realizamos la inyeccion por constructor
    public EventoRepository(EventoJpa jpa) {
        this.jpa = jpa;
    }

    // Listamos todos los eventos que pertenecen a un usuario
    public List<EventoEntitie> listar(Long usId) {
        return jpa.findByUsId(usId);
    }

    // Buscamos un evento por su id y el id del usuario
    public Optional<EventoEntitie> buscar(Long evId, Long usId) {
        return jpa.findByEvIdAndUsId(evId, usId);
    }

    // Guardamos un evento nuevo o actualizamos uno existente
    public EventoEntitie guardar(EventoEntitie evento) {
        return jpa.saveAndFlush(evento);
    }

    // Eliminamos el evento de la base de datos
    public void eliminar(EventoEntitie evento) {
        jpa.delete(evento);
    }
}
