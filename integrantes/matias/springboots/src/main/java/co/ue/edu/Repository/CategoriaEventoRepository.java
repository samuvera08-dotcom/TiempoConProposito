package co.ue.edu.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import co.ue.edu.Entities.CategoriaEventoEntitie;
import co.ue.edu.Jpa.CategoriaEventoJpa;

@Repository
public class CategoriaEventoRepository {

    private final CategoriaEventoJpa jpa;

    public CategoriaEventoRepository(CategoriaEventoJpa jpa) {
        this.jpa = jpa;
    }

    public List<CategoriaEventoEntitie> listar(Long usId) {
        return jpa.findByUsId(usId);
    }

    public Optional<CategoriaEventoEntitie> buscar(Long categoriaId, Long usId) {
        return jpa.findByCategoriaIdAndUsId(categoriaId, usId);
    }

    public CategoriaEventoEntitie guardar(CategoriaEventoEntitie categoria) {
        return jpa.saveAndFlush(categoria);
    }

    public void eliminar(CategoriaEventoEntitie categoria) {
        jpa.delete(categoria);
    }
}
