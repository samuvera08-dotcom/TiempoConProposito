package co.ue.edu.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import co.ue.edu.entities.SesionEstudio;


public interface SesionEstudioJpa extends JpaRepository<SesionEstudio, Long> {

	//Query hace que no elimina el registro, solo cambia su estado a 'INACTIVA'
	//Param id es decir: el valor que recibas en este parámetro, ponlo donde dice :id
	
    @Modifying			//indica que la consulta modifica datos
    @Transactional		//ejecuta la actualizacion dentro de una transaccion
    @Query("""
            UPDATE SesionEstudio s
            SET s.sesEstado = 'INACTIVO'
            WHERE s.sesId = :id
            """)
    int darDeBaja(@Param("id") long id);
}
