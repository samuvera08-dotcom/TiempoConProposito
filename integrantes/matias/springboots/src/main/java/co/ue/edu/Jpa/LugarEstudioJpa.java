package co.ue.edu.Jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.ue.edu.Entities.LugarEstudioEntitie;

public interface LugarEstudioJpa extends JpaRepository<LugarEstudioEntitie, Long> {

    List<LugarEstudioEntitie> findByUsId(Long usId);

    Optional<LugarEstudioEntitie> findByLugarIdAndUsId(Long lugarId, Long usId);
}
