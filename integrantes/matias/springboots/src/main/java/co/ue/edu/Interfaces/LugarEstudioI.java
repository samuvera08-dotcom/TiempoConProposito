package co.ue.edu.Interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.Entities.LugarEstudioEntitie;
import co.ue.edu.agenda.LugarEstudioEntrada;

public interface LugarEstudioI {

    List<LugarEstudioEntitie> listar(Long usId);

    Optional<LugarEstudioEntitie> buscar(Long lugarId, Long usId);

    LugarEstudioEntitie crear(Long usId, LugarEstudioEntrada entrada);

    LugarEstudioEntitie editar(Long lugarId, Long usId, LugarEstudioEntrada entrada);

    void eliminar(Long lugarId, Long usId);
}
