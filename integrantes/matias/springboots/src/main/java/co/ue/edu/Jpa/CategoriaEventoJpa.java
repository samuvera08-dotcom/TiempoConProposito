package co.ue.edu.Jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.ue.edu.Entities.CategoriaEventoEntitie;

public interface CategoriaEventoJpa extends JpaRepository<CategoriaEventoEntitie, Long> {

    List<CategoriaEventoEntitie> findByUsId(Long usId);

    Optional<CategoriaEventoEntitie> findByCategoriaIdAndUsId(Long categoriaId, Long usId);
}
