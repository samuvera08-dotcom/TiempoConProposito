package co.ue.edu.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import co.ue.edu.Entities.RecordatorioEntitie;
import co.ue.edu.Jpa.RecordatorioJpa;

@Repository
public class RecordatorioRepository {

    private final RecordatorioJpa jpa;

    public RecordatorioRepository(RecordatorioJpa jpa) {
        this.jpa = jpa;
    }

    public List<RecordatorioEntitie> listar(Long usId) {
        return jpa.findByEvento_UsId(usId);
    }

    public Optional<RecordatorioEntitie> buscar(Long recordatorioId, Long usId) {
        return jpa.findByRecordatorioIdAndEvento_UsId(recordatorioId, usId);
    }

    public RecordatorioEntitie guardar(RecordatorioEntitie recordatorio) {
        return jpa.saveAndFlush(recordatorio);
    }

    public void eliminar(RecordatorioEntitie recordatorio) {
        jpa.delete(recordatorio);
    }
}
