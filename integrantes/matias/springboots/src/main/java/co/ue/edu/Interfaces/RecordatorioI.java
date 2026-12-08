package co.ue.edu.Interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.Entities.RecordatorioEntitie;
import co.ue.edu.agenda.RecordatorioEntrada;

public interface RecordatorioI {

    List<RecordatorioEntitie> listar(Long usId);

    Optional<RecordatorioEntitie> buscar(Long recordatorioId, Long usId);

    RecordatorioEntitie crear(Long usId, RecordatorioEntrada entrada);

    RecordatorioEntitie editar(Long recordatorioId, Long usId, RecordatorioEntrada entrada);

    void eliminar(Long recordatorioId, Long usId);
}
