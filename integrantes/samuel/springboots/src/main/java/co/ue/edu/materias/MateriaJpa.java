package co.ue.edu.materias;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MateriaJpa extends JpaRepository<MateriaEntitie, Long> {
	List<MateriaEntitie> findByUsuarioId(Long usuarioId);  //este obtiene las materias del usuario

	Optional<MateriaEntitie> findByIdAndUsuarioId(Long id, Long usuarioId);  //este va a buscar por ID de materia y del ID del usuario
}



/* El método save y delete están 
 * gracias a JpaRepository que esta de dependencia en el pom.
 */