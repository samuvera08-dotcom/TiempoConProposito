package co.ue.edu.recursos;

import java.util.List;
import java.util.Optional;
import co.ue.edu.materias.MateriaJpa;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class RecursoEstudioService {
    private final RecursoEstudioRepository repository;
    private final MateriaJpa materiaJpa;

    public RecursoEstudioService(RecursoEstudioRepository repository, MateriaJpa materiaJpa) {
        this.repository = repository;
        this.materiaJpa = materiaJpa;
    }

    private void comprobarMateria(Long usuarioId, Long materiaId) {
        if (materiaJpa.findByIdAndUsuarioId(materiaId, usuarioId).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Materia no encontrada");
        }
    }

    private void validar(RecursoEstudioEntitie dato) {
        if (dato == null) {
            throw new IllegalArgumentException("Los datos son obligatorios");
        }
        if (dato.getTitulo() == null || dato.getTitulo().isBlank() || dato.getTitulo().strip().length() > 150) {
            throw new IllegalArgumentException("Revisa el campo titulo");
        }
        if (dato.getUbicacion() == null || dato.getUbicacion().isBlank() || dato.getUbicacion().strip().length() > 500) {
            throw new IllegalArgumentException("Revisa el campo ubicacion");
        }
    }

    public List<RecursoEstudioEntitie> listar(Long usuarioId, Long materiaId) {
        comprobarMateria(usuarioId, materiaId);
        return repository.listar(materiaId);
    }

    public Optional<RecursoEstudioEntitie> buscar(Long usuarioId, Long materiaId, Long id) {
        comprobarMateria(usuarioId, materiaId);
        return repository.buscar(materiaId, id);
    }

    public RecursoEstudioEntitie guardar(Long usuarioId, Long materiaId, RecursoEstudioEntitie dato) {
        validar(dato);
        if (dato.getId() != null) {
            throw new IllegalArgumentException("El ID se genera automáticamente");
        }
        comprobarMateria(usuarioId, materiaId);
        dato.setMateriaId(materiaId);
        dato.setTitulo(dato.getTitulo().strip());
        dato.setUbicacion(dato.getUbicacion().strip());
        return repository.guardar(dato);
    }

    public Optional<RecursoEstudioEntitie> actualizar(Long usuarioId, Long materiaId, Long id, RecursoEstudioEntitie dato) {
        validar(dato);
        comprobarMateria(usuarioId, materiaId);
        dato.setTitulo(dato.getTitulo().strip());
        dato.setUbicacion(dato.getUbicacion().strip());
        return repository.actualizar(materiaId, id, dato);
    }

    public boolean eliminar(Long usuarioId, Long materiaId, Long id) {
        comprobarMateria(usuarioId, materiaId);
        return repository.eliminar(materiaId, id);
    }
}
