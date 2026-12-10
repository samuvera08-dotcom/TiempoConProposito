package co.ue.edu.temas;

import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import co.ue.edu.materias.MateriaJpa;

@Service
@Transactional
public class TemaService {
	private final TemaRepository repository;  //recibe TemaRepository y el materiaJPA
	private final MateriaJpa materiaJpa;

	public TemaService(TemaRepository repository, MateriaJpa materiaJpa) {
		this.repository = repository;
		this.materiaJpa = materiaJpa;
	}
//busca por id en el jpa de materia si no existe va devolver de una el 404 
	private void comprobarMateria(Long usuarioId, Long materiaId) {
		if (materiaJpa.findByIdAndUsuarioId(materiaId, usuarioId).isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Materia no encontrada");
		}
	}
//este exigue siemore un contenido hatsa de 150 esta en la bd
	private void validar(TemaEntitie tema) {
	    if (tema == null || tema.getNombre() == null
	            || tema.getNombre().isBlank()) {
	        throw new IllegalArgumentException(
	            "El nombre del tema es obligatorio"
	        );
	    }

	    if (tema.getNombre().strip().length() > 150) {
	        throw new IllegalArgumentException(
	            "El nombre no puede superar los 150 caracteres"
	        );
	    }
	}

	public List<TemaEntitie> listar(Long usuarioId, Long materiaId) {
		comprobarMateria(usuarioId, materiaId);
		return repository.listar(materiaId);
	}

	public Optional<TemaEntitie> buscar(Long usuarioId, Long materiaId, Long id) {
		comprobarMateria(usuarioId, materiaId);
		return repository.buscar(materiaId, id);
	}
//toma materiaid desde la ruta y lo asigna al tema 
	public TemaEntitie guardar(Long usuarioId, Long materiaId, TemaEntitie tema) {
		validar(tema);
		if (tema.getId() != null) {
			throw new IllegalArgumentException("El ID se genera automáticamente");
		}
		comprobarMateria(usuarioId, materiaId);
		tema.setMateriaId(materiaId);
		tema.setNombre(tema.getNombre().strip());
		return repository.guardar(tema);
	}
 //logica de negocio --> primero se comprueba la materia si existe y luego se busca el tema 
	public Optional<TemaEntitie> actualizar(Long usuarioId, Long materiaId, Long id, TemaEntitie tema) {
		validar(tema);
		comprobarMateria(usuarioId, materiaId);
		tema.setNombre(tema.getNombre().strip());
		return repository.actualizar(materiaId, id, tema);
	}
	//logica de negocio --> primero se comprueba la materia si existe y luego se busca el tema 
	public boolean eliminar(Long usuarioId, Long materiaId, Long id) {
		comprobarMateria(usuarioId, materiaId);
		return repository.eliminar(materiaId, id);
	}

}
