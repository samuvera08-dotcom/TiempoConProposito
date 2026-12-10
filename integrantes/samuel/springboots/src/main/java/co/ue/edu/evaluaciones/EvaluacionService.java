package co.ue.edu.evaluaciones;

import java.util.List;
import java.util.Optional;
import co.ue.edu.materias.MateriaJpa;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class EvaluacionService {
    private final EvaluacionRepository repository;
    private final MateriaJpa materiaJpa;

    public EvaluacionService(EvaluacionRepository repository, MateriaJpa materiaJpa) {
        this.repository = repository;
        this.materiaJpa = materiaJpa;
    }

    private void comprobarMateria(Long usuarioId, Long materiaId) {
        if (materiaJpa.findByIdAndUsuarioId(materiaId, usuarioId).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Materia no encontrada");
        }
    }

    private void validar(EvaluacionEntitie dato) {
        if (dato == null) {
            throw new IllegalArgumentException("Los datos son obligatorios");
        }
        if (dato.getTitulo() == null || dato.getTitulo().isBlank() || dato.getTitulo().strip().length() > 150) {
            throw new IllegalArgumentException("Revisa el campo titulo");
        }
        if (dato.getFecha() == null) {
            throw new IllegalArgumentException("Revisa el campo fecha");
        }
    }

    public List<EvaluacionEntitie> listar(Long usuarioId, Long materiaId) {
        comprobarMateria(usuarioId, materiaId);
        return repository.listar(materiaId);
    }

    public Optional<EvaluacionEntitie> buscar(Long usuarioId, Long materiaId, Long id) {
        comprobarMateria(usuarioId, materiaId);
        return repository.buscar(materiaId, id);
    }

    public EvaluacionEntitie guardar(Long usuarioId, Long materiaId, EvaluacionEntitie dato) {
        validar(dato);
        if (dato.getId() != null) {
            throw new IllegalArgumentException("El ID se genera automáticamente");
        }
        comprobarMateria(usuarioId, materiaId);
        dato.setMateriaId(materiaId);
        dato.setTitulo(dato.getTitulo().strip());
        return repository.guardar(dato);
    }

    public Optional<EvaluacionEntitie> actualizar(Long usuarioId, Long materiaId, Long id, EvaluacionEntitie dato) {
        validar(dato);
        comprobarMateria(usuarioId, materiaId);
        dato.setTitulo(dato.getTitulo().strip());
        return repository.actualizar(materiaId, id, dato);
    }

    public boolean eliminar(Long usuarioId, Long materiaId, Long id) {
        comprobarMateria(usuarioId, materiaId);
        return repository.eliminar(materiaId, id);
    }
}
