package co.ue.edu.Jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.ue.edu.Entities.EventoEntitie;

// Extendemos de JpaRepository para utilizar los metodos
// de consulta, guardado, actualizacion y eliminacion
public interface EventoJpa extends JpaRepository<EventoEntitie, Long> {

    // Consultamos todos los eventos de un usuario mediante su id
    List<EventoEntitie> findByUsId(Long usId);

    // Buscamos un evento mediante su id y el id del usuario
    // para comprobar que pertenece al usuario correspondiente
    Optional<EventoEntitie> findByEvIdAndUsId(Long evId, Long usId);

}
