package co.ue.edu.presupuesto.jpa;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import co.ue.edu.presupuesto.entities.PerfilDeUsuarioEntitie;

public interface PerfilDeUsuarioJpa extends JpaRepository<PerfilDeUsuarioEntitie, Long> {
    List<PerfilDeUsuarioEntitie> findAllByOrderByUsId();
}
