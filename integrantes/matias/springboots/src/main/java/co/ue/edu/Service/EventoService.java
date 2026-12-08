package co.ue.edu.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;

import co.ue.edu.Entities.EventoEntitie;
import co.ue.edu.Interfaces.EventoI;
import co.ue.edu.Repository.EventoRepository;
import co.ue.edu.agenda.EventoEntrada;

// Indicamos que esta clase pertenece a la capa Service
@Service

// Permite realizar las operaciones dentro de una transaccion
@Transactional
public class EventoService implements EventoI {

    private final EventoRepository repository;
    private final CategoriaEventoService categorias;
    private final LugarEstudioService lugares;

    //  inyeccion por constructor
    public EventoService(EventoRepository repository, CategoriaEventoService categorias,
            LugarEstudioService lugares) {
        super();
        this.repository = repository;
        this.categorias = categorias;
        this.lugares = lugares;
    }

    // Listar todos los eventos de un usuario
    @Override
    public List<EventoEntitie> listar(Long usId) {
        return repository.listar(usId);
    }

    // Buscamos un evento por su id y el id del usuario
    @Override
    public Optional<EventoEntitie> buscar(Long evId, Long usId) {
        return repository.buscar(evId, usId);
    }

    // Metodo para crear un nuevo evento
    @Override
    public EventoEntitie crear(Long usId, EventoEntrada entrada) {

        try {

            // Validar que las horas ingresadas sean correctas
            validarHoras(entrada);

            // Crear un nuevo objeto de tipo EventoEntitie
            EventoEntitie evento = new EventoEntitie();

            // Asignar los datos ingresados por el usuario
            evento.setUsId(usId);
            evento.setEvTitulo(entrada.getEvTitulo());
            evento.setEvDescripcion(entrada.getEvDescripcion());
            evento.setEvFecha(entrada.getEvFecha());
            evento.setEvHoraInicio(entrada.getEvHoraInicio());
            evento.setEvHoraFin(entrada.getEvHoraFin());
            asignarCategoria(evento, entrada);
            asignarLugar(evento, entrada);

            // Enviamos el evento al repository para guardarlo
            return repository.guardar(evento);

        } catch (DataIntegrityViolationException e) {

            // Retornamos un error 409 si se presenta un
            // problema con las restricciones de la base de datos
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Error al guardar el evento");
        }
    }

    // Metodo para actualizar un evento existente
    @Override
    public EventoEntitie editar(Long evId, Long usId,
            EventoEntrada entrada) {

        try {

            // Buscamos el evento que queremos modificar
            Optional<EventoEntitie> optional =
                    repository.buscar(evId, usId);

            // Verificamos si el evento existe
            if (optional.isPresent()) {

                // Validamos las nuevas horas del evento
                validarHoras(entrada);

                // Obtenemos el evento encontrado
                EventoEntitie evento = optional.get();

                // Actualizamos los datos del evento
                evento.setEvTitulo(entrada.getEvTitulo());
                evento.setEvDescripcion(entrada.getEvDescripcion());
                evento.setEvFecha(entrada.getEvFecha());
                evento.setEvHoraInicio(entrada.getEvHoraInicio());
                evento.setEvHoraFin(entrada.getEvHoraFin());
                asignarCategoria(evento, entrada);
                asignarLugar(evento, entrada);

                // Guardamos los cambios realizados
                return repository.guardar(evento);

            } else {

                // Si el evento no existe retornar un error 404
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Evento no encontrado");
            }

        } catch (DataIntegrityViolationException e) {

            // Manejamos posibles errores al actualizar
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Error al actualizar el evento");
        }
    }

    // Metodo para eliminar un evento
    @Override
    public void eliminar(Long evId, Long usId) {

        try {

            // Buscamos el evento antes de eliminarlo
            Optional<EventoEntitie> optional =
                    repository.buscar(evId, usId);

            // Comprobamos si el evento existe
            if (optional.isPresent()) {

                // Eliminamos el evento encontrado
                repository.eliminar(optional.get());

            } else {

                // Retornamos un error si no encontramos el evento
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Evento no encontrado");
            }

        } catch (DataIntegrityViolationException e) {

            // Manejamos posibles errores al eliminar el evento
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Error al eliminar el evento");
        }
    }

    private void asignarCategoria(EventoEntitie evento, EventoEntrada entrada) {
        if (entrada.tieneCategoriaIndicada()) {
            Long categoriaId = entrada.getCategoriaId();
            if (categoriaId != null) {
                categorias.buscarDelUsuario(categoriaId, evento.getUsId());
            }
            evento.setCategoriaId(categoriaId);
        }
    }

    private void asignarLugar(EventoEntitie evento, EventoEntrada entrada) {
        if (entrada.tieneLugarIndicado()) {
            Long lugarId = entrada.getLugarId();
            if (lugarId != null) {
                lugares.buscarDelUsuario(lugarId, evento.getUsId());
            }
            evento.setLugarId(lugarId);
        }
    }

    // Metodo privado para validar las horas del evento
    private void validarHoras(EventoEntrada entrada) {

        // Verificamos que el usuario ingrese una hora de inicio
        if (entrada.getEvHoraInicio() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe ingresar una hora de inicio");
        }

        // Verificamos que el usuario ingrese una hora final
        if (entrada.getEvHoraFin() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe ingresar una hora final");
        }

        // Comprobamos que la hora final sea mayor a la inicial
        // Si no se cumple la condicion retornamos un error 400
        if (entrada.getEvHoraFin().isAfter(
                entrada.getEvHoraInicio()) == false) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Horario incorrecto");
        }
    }
}
