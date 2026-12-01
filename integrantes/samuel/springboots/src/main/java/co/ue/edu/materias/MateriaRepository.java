package co.ue.edu.materias;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class MateriaRepository implements MateriaI {
	private final MateriaJpa jpa;

	public MateriaRepository(MateriaJpa jpa) {  //INJECCION DE DATOS POR CONSTRUCTOR
		this.jpa = jpa;
	}

	@Override
	public List<MateriaEntitie> listar(Long usuarioId) {
		return jpa.findByUsuarioId(usuarioId);
	}

	@Override
	public Optional<MateriaEntitie> buscar(Long usuarioId, Long id) {
		return jpa.findByIdAndUsuarioId(id, usuarioId);
	}

	@Override
	public MateriaEntitie guardar(MateriaEntitie materia) {
		return jpa.save(materia);
	}

	@Override
	public Optional<MateriaEntitie> actualizar(Long usuarioId, Long id, MateriaEntitie datos) {
		Optional<MateriaEntitie> resultado = buscar(usuarioId, id);
		if (resultado.isEmpty()) {
			return Optional.empty();    //EN ESTE METODO ACTUALIZAR SE CONSERVA EL ID Y EL USUARIO DE LA FILA DE LA BD
		}
		MateriaEntitie materia = resultado.get();
		materia.setNombre(datos.getNombre());
		materia.setDescripcion(datos.getDescripcion());
		return Optional.of(jpa.save(materia));
	}

	@Override
	public boolean eliminar(Long usuarioId, Long id) {
		Optional<MateriaEntitie> resultado = buscar(usuarioId, id);
		if (resultado.isEmpty()) {
			return false;
		}
		jpa.delete(resultado.get());
		jpa.flush();  //ESTE FLUSH NOS VA A AYUDAR A ENVIAR UN BORRADO A LA BD PARA MIRAR SI HAY DATOS QUE SE RELACIONEN Y LO PUEDAN IMPEDIR ELIMINARLOS
		return true;
	}
}