package co.ue.edu.Interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.Entities.ReglaRepeticionEntitie;
import co.ue.edu.agenda.ReglaRepeticionEntrada;

public interface ReglaRepeticionI {

    List<ReglaRepeticionEntitie> listar(Long usId);

    Optional<ReglaRepeticionEntitie> buscar(Long reglaId, Long usId);

    ReglaRepeticionEntitie crear(Long usId, ReglaRepeticionEntrada entrada);

    ReglaRepeticionEntitie editar(Long reglaId, Long usId, ReglaRepeticionEntrada entrada);

    void eliminar(Long reglaId, Long usId);
}
