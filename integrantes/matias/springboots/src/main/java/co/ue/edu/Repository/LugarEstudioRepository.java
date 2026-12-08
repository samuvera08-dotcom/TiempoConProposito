package co.ue.edu.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import co.ue.edu.Entities.LugarEstudioEntitie;
import co.ue.edu.Jpa.LugarEstudioJpa;

@Repository
public class LugarEstudioRepository {

    private final LugarEstudioJpa jpa;

    public LugarEstudioRepository(LugarEstudioJpa jpa) {
        this.jpa = jpa;
    }

    public List<LugarEstudioEntitie> listar(Long usId) {
        return jpa.findByUsId(usId);
    }

    public Optional<LugarEstudioEntitie> buscar(Long lugarId, Long usId) {
        return jpa.findByLugarIdAndUsId(lugarId, usId);
    }

    public LugarEstudioEntitie guardar(LugarEstudioEntitie lugar) {
        return jpa.saveAndFlush(lugar);
    }

    public void eliminar(LugarEstudioEntitie lugar) {
        jpa.delete(lugar);
    }
}
