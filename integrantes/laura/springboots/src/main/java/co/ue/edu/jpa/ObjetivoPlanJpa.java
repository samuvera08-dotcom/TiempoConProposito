package co.ue.edu.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import co.ue.edu.entities.ObjetivoPlan;

public interface ObjetivoPlanJpa extends JpaRepository<ObjetivoPlan, Long> {
	@Modifying
    @Transactional
    @Query("DELETE FROM ObjetivoPlan o WHERE o.objetivoId = :id")
    int darDeBaja(@Param("id") long id);


}
