 package co.ue.edu.temas;
 import java.util.List;
 import java.util.Optional;
 import org.springframework.data.jpa.repository.JpaRepository;
 
 
 public interface TemaJpa extends JpaRepository<TemaEntitie, Long> {  // como se extiende de JPA va tener el save y delete 
     List<TemaEntitie> findByMateriaId(Long materiaId); //el findby id va a buscar los temas de la materia
     Optional<TemaEntitie> findByIdAndMateriaId(Long id, Long materiaId); // este busca el tema que pertenece a esa materia 
     //los atributos son los que estan en la entitie
}
