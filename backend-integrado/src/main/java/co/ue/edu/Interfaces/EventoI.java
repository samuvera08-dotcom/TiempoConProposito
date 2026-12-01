package co.ue.edu.Interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.Entities.EventoEntitie;
import co.ue.edu.agenda.EventoEntrada;

// Interfaz donde definimos los metodos del CRUD de evento
public interface EventoI {

    // Listamos todos los eventos que pertenecen a un usuario
    List<EventoEntitie> listar(Long usId);

    // Buscamos un evento por su id y el id del usuario
    // Usamos Optional porque puede que el evento no exista
    Optional<EventoEntitie> buscar(Long evId, Long usId);

    // Creamos un evento con los datos ingresados por el usuario
    EventoEntitie crear(Long usId, EventoEntrada entrada);

    // Modificamos los datos de un evento existente
    EventoEntitie editar(Long evId, Long usId, EventoEntrada entrada);

    // Eliminamos un evento por su id y el id del usuario
    void eliminar(Long evId, Long usId);

}
