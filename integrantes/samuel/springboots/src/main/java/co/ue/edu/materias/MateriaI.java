package co.ue.edu.materias;

import java.util.List;
import java.util.Optional;

public interface MateriaI { //ESTABLECE TODOS LOS METODOS QUE VAMOS A USAR EN SERVICE Y REPOSITORY
	List<MateriaEntitie> listar(Long usuarioId);

	Optional<MateriaEntitie> buscar(Long usuarioId, Long id);

	MateriaEntitie guardar(MateriaEntitie materia);

	Optional<MateriaEntitie> actualizar(Long usuarioId, Long id, MateriaEntitie materia);

	boolean eliminar(Long usuarioId, Long id);  //EL OPTIONAL NOS VA A AYUDAR A REPRESENTAR UN RESULTADO QUE PUEDE EXISTIR O NO 
}