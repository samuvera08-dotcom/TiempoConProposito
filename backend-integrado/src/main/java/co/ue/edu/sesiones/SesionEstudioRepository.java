package co.ue.edu.sesiones;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository  
public class SesionEstudioRepository implements SesionEstudioI {

    // Usa el Jpa para hablar con la base de datos
    private final SesionEstudioJpa jpa;

    public SesionEstudioRepository(SesionEstudioJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<SesionEstudioEntitie> listar() {
        return jpa.findAll();
    }

    @Override
    public Optional<SesionEstudioEntitie> buscar(Long id) {
        return jpa.findById(id);
    }

    @Override
    public SesionEstudioEntitie guardar(SesionEstudioEntitie s) {
        return jpa.save(s);
    }

    @Override
    public SesionEstudioEntitie actualizar(SesionEstudioEntitie s) {
        return jpa.save(s);   
    }

    @Override
    public void eliminar(Long id) {
        jpa.deleteById(id);
    }
}
