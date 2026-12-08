package co.ue.edu.Interfaces;

import java.util.List;
import java.util.Optional;

import co.ue.edu.Entities.CategoriaEventoEntitie;
import co.ue.edu.agenda.CategoriaEventoEntrada;

public interface CategoriaEventoI {

    List<CategoriaEventoEntitie> listar(Long usId);

    Optional<CategoriaEventoEntitie> buscar(Long categoriaId, Long usId);

    CategoriaEventoEntitie crear(Long usId, CategoriaEventoEntrada entrada);

    CategoriaEventoEntitie editar(Long categoriaId, Long usId, CategoriaEventoEntrada entrada);

    void eliminar(Long categoriaId, Long usId);
}
