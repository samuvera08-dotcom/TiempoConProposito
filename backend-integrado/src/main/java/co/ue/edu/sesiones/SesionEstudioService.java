package co.ue.edu.sesiones;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service  
public class SesionEstudioService implements SesionEstudioI {

    // Ahora el Service usa el Repository 
    private final SesionEstudioRepository repo;

    public SesionEstudioService(SesionEstudioRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<SesionEstudioEntitie> listar() {
        return repo.listar();
    }

    @Override
    public Optional<SesionEstudioEntitie> buscar(Long id) {
        return repo.buscar(id);
    }

    // busca sesiones
    public SesionEstudioEntitie ver(Long id) {
        return repo.buscar(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Sesion no encontrada"));
    }

    @Override
    public SesionEstudioEntitie guardar(SesionEstudioEntitie s) {
        validar(s);
        s.setSesId(null);          
        return repo.guardar(s);
    }

    @Override
    public SesionEstudioEntitie actualizar(SesionEstudioEntitie s) {
        ver(s.getSesId());        
        validar(s);
        s.setSesTema(s.getSesTema().strip());
        s.setSesEstado(s.getSesEstado().strip());
        return repo.actualizar(s);
    }

    @Override
    public void eliminar(Long id) {
        ver(id);                   
        repo.eliminar(id);
    }

    // Verifica que los datos esten bien ingresados antes de guardar
    private void validar(SesionEstudioEntitie s) {
        if (s.getSesTema() == null || s.getSesTema().isBlank() || s.getSesTema().length() > 150) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "El tema es obligatorio y maximo 150 caracteres");
        }
        if (s.getSesEstado() == null || s.getSesEstado().isBlank() || s.getSesEstado().length() > 30) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "El estado es obligatorio y maximo 30 caracteres");
        }
        if (s.getpId() == null || s.getEvId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "El plan (pId) y el evento (evId) son obligatorios");
        }
    }
}
