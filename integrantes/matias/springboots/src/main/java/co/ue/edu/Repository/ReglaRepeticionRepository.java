package co.ue.edu.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import co.ue.edu.Entities.ReglaRepeticionEntitie;
import co.ue.edu.Jpa.ReglaRepeticionJpa;

@Repository
public class ReglaRepeticionRepository {

    private final ReglaRepeticionJpa jpa;

    public ReglaRepeticionRepository(ReglaRepeticionJpa jpa) {
        this.jpa = jpa;
    }

    public List<ReglaRepeticionEntitie> listar(Long usId) {
        return jpa.findByEvento_UsId(usId);
    }

    public Optional<ReglaRepeticionEntitie> buscar(Long reglaId, Long usId) {
        return jpa.findByReglaIdAndEvento_UsId(reglaId, usId);
    }

    public ReglaRepeticionEntitie guardar(ReglaRepeticionEntitie regla) {
        return jpa.saveAndFlush(regla);
    }

    public void eliminar(ReglaRepeticionEntitie regla) {
        jpa.delete(regla);
    }
}
