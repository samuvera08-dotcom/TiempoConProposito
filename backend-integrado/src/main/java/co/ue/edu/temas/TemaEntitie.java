
package co.ue.edu.temas;

import jakarta.persistence.*;

@Entity  //relacionan la clase con la tabla
@Table(name = "tema")
public class TemaEntitie {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tema_id")
	private Long id;
	@Column(name = "mat_id", nullable = false)
	private Long materiaId; //este guarda a mat_id
	@Column(name = "nombre", nullable = false, length = 150)
	private String nombre;
	@Column(name = "descripcion", columnDefinition = "TEXT")
	private String descripcion;

	public TemaEntitie() {
	}  //el contructor vacio es el que usa el JPA

	public Long getId() {
		return id;
	}

	public Long getMateriaId() {
		return materiaId;  
	}

	public void setMateriaId(Long materiaId) {
		this.materiaId = materiaId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
}
