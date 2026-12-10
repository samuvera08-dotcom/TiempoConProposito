package co.ue.edu.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import co.ue.edu.entities.Entregable;

public interface EntregableJpa extends JpaRepository<Entregable, Long> {
	@Modifying
    @Transactional
    @Query("DELETE FROM Entregable e WHERE e.entregableId = :id")
    int darDeBaja(@Param("id") long id);

}
