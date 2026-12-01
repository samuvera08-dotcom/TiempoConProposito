package co.ue.edu.temas;

import java.util.List;
import java.util.Optional;

public interface TemaI { //metodos que implementaremos en el codigo
	List<TemaEntitie> listar(Long materiaId); //el list nos devolvera varios temas 

	Optional<TemaEntitie> buscar(Long materiaId, Long id); // este optional puede ser un tema que se pueda encontrar o no 

	TemaEntitie guardar(TemaEntitie tema);

	Optional<TemaEntitie> actualizar(Long materiaId, Long id, TemaEntitie datos);

	boolean eliminar(Long materiaId, Long id); //indica si la elimiancion si se realizo
}
