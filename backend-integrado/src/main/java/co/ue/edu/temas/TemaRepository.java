package co.ue.edu.temas;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class TemaRepository implements TemaI { //implementa el interface y recibe al Jpa por contructor
	private final TemaJpa jpa;

	public TemaRepository(TemaJpa jpa) {
		this.jpa = jpa;
	}

	@Override
	public List<TemaEntitie> listar(Long materiaId) {
		return jpa.findByMateriaId(materiaId);
	}

	@Override
	public Optional<TemaEntitie> buscar(Long materiaId, Long id) {
		return jpa.findByIdAndMateriaId(id, materiaId);
	}

	@Override
	public TemaEntitie guardar(TemaEntitie tema) {
		return jpa.save(tema);
	}

	@Override
	public Optional<TemaEntitie> actualizar(Long materiaId, Long id, TemaEntitie datos) {
		Optional<TemaEntitie> resultado = buscar(materiaId, id); //logica de negocio --> primero se busca el tema y se conserva su ID y materiaID
		if (resultado.isEmpty()) {
			return Optional.empty();
		}
		TemaEntitie tema = resultado.get();
		tema.setNombre(datos.getNombre());
		tema.setDescripcion(datos.getDescripcion());
		return Optional.of(jpa.save(tema));
	}

	@Override
	public boolean eliminar(Long materiaId, Long id) {

		Optional<TemaEntitie> resultado = buscar(materiaId, id);
		if (resultado.isEmpty()) {
			return false;
		}
		jpa.delete(resultado.get());
		jpa.flush(); //flush envia el cambio a la base de datos para detectar si hay algo que genera conflictos
		return true;
	}
}

