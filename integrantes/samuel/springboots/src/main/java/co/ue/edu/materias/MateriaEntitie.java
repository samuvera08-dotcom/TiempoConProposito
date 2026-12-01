
package co.ue.edu.materias;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity   //ACTIVA EL MAPEO DEL JPA
@Table(name = "materia")
public class MateriaEntitie {
	@Id  //ID MARCA LA LLAVE PRIMARIA
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "mat_id")
	private Long id;
	@Column(name = "mat_nombre", nullable = false, length = 100)
	private String nombre;
	@Column(name = "mat_descripcion", length = 255)
	private String descripcion;
	@Column(name = "us_id", nullable = false)
	private Long usuarioId;

	public MateriaEntitie() {
	} //ESTE CONSTRUCTOR VACIO PERMITE AL JPA CREAR OBJETOS AL GENERAR UNA CONSULTA

	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {  //ESTOS GET PERMITEN LEER LOS ATRIBUTOS Y LOS SETTER LOS QUE SON MODIFICLABLES 
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getUsuarioId() {
		return usuarioId;
	}

	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}
}