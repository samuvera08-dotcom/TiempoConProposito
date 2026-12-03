package co.edu.ue.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import co.edu.ue.entities.PlanEstudio;

public interface PlanEstudioJpa extends JpaRepository<PlanEstudio, Long>{
	@Modifying
    @Transactional
    @Query("DELETE FROM PlanEstudio p WHERE p.pId = :id")
    int darDeBaja(@Param("id") long id);

}
