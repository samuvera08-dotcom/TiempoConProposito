package co.ue.edu.Jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.ue.edu.Entities.RecordatorioEntitie;

public interface RecordatorioJpa extends JpaRepository<RecordatorioEntitie, Long> {

    List<RecordatorioEntitie> findByEvento_UsId(Long usId);

    Optional<RecordatorioEntitie> findByRecordatorioIdAndEvento_UsId(Long recordatorioId, Long usId);
}
