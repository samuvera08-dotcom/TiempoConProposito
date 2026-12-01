package co.ue.edu.materias;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MateriaService implements MateriaI {
	private final MateriaRepository repository;

	public MateriaService(MateriaRepository repository) { // SE RECIBE EL REPOSITORIO POR CONSTRUCTOR
		this.repository = repository;
	}

	private boolean datosValidos(MateriaEntitie materia) {
		return materia != null && materia.getNombre() != null && !materia.getNombre().isBlank()
				&& materia.getNombre().strip().length() <= 100
				&& (materia.getDescripcion() == null || materia.getDescripcion().length() <= 255); 
		// Comprueba que el nombre sea válido y que la descripción
		
		// respete la longitud permitida por la base de datos 100 Y 255.

	}

	@Override
	public List<MateriaEntitie> listar(Long usuarioId) {
		return repository.listar(usuarioId);
	}
	// Devuelve las materias asociadas al usuario indicado.
	@Override
	public Optional<MateriaEntitie> buscar(Long usuarioId, Long id) {
		return repository.buscar(usuarioId, id);
	}
	// Busca una materia por su ID y el ID del usuario.
	@Override
	public MateriaEntitie guardar(MateriaEntitie materia) {  //logica de negocio --> primero se verifican los datos antes de guardar 
		if (!datosValidos(materia) || materia.getUsuarioId() == null || materia.getId() != null) { //La BD comprueba que el usuario id exista 
			throw new IllegalArgumentException("Datos de materia inválidos");   
		}
		materia.setNombre(materia.getNombre().strip());
		return repository.guardar(materia);
	}
	// Valida los datos y guarda una materia nueva.

	@Override
	public Optional<MateriaEntitie> actualizar(Long usuarioId, Long id, MateriaEntitie materia) {
		if (!datosValidos(materia)) {
			throw new IllegalArgumentException("Datos de materia inválidos");
		}
		materia.setNombre(materia.getNombre().strip()); // ---> el strip corta los espacios que puede llegar a poner ej: '  matematicas ' quedaria 'matematicas'
		return repository.actualizar(usuarioId, id, materia);
	}  //El repositorio primero busca por la materia ID y su USUARIO

	@Override
	public boolean eliminar(Long usuarioId, Long id) {
		return repository.eliminar(usuarioId, id);
	}// Solicita eliminar la materia y devuelve si se encontró.

}
