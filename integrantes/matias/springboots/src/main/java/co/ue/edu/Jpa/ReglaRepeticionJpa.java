package co.ue.edu.Jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.ue.edu.Entities.ReglaRepeticionEntitie;

public interface ReglaRepeticionJpa extends JpaRepository<ReglaRepeticionEntitie, Long> {

    List<ReglaRepeticionEntitie> findByEvento_UsId(Long usId);

    Optional<ReglaRepeticionEntitie> findByReglaIdAndEvento_UsId(Long reglaId, Long usId);
}
