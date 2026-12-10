package co.ue.edu.entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the metodo_estudio database table.
 * 
 */
@Entity
@Table(name="metodo_estudio")
@NamedQuery(name="MetodoEstudio.findAll", query="SELECT m FROM MetodoEstudio m")
public class MetodoEstudio implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="metodo_id")
	private long metodoId;

	@Lob
	private String instrucciones;

	private String nombre;

	@Column(name="us_id")
	private java.math.BigInteger usId;

	//bi-directional many-to-one association to SesionEstudio
	@OneToMany(mappedBy="metodoEstudio")
	private List<SesionEstudio> sesionEstudios;

	public MetodoEstudio() {
	}

	public long getMetodoId() {
		return this.metodoId;
	}

	public void setMetodoId(long metodoId) {
		this.metodoId = metodoId;
	}

	public String getInstrucciones() {
		return this.instrucciones;
	}

	public void setInstrucciones(String instrucciones) {
		this.instrucciones = instrucciones;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public java.math.BigInteger getUsId() {
		return this.usId;
	}

	public void setUsId(java.math.BigInteger usId) {
		this.usId = usId;
	}

	public List<SesionEstudio> getSesionEstudios() {
		return this.sesionEstudios;
	}

	public void setSesionEstudios(List<SesionEstudio> sesionEstudios) {
		this.sesionEstudios = sesionEstudios;
	}

	public SesionEstudio addSesionEstudio(SesionEstudio sesionEstudio) {
		getSesionEstudios().add(sesionEstudio);
		sesionEstudio.setMetodoEstudio(this);

		return sesionEstudio;
	}

	public SesionEstudio removeSesionEstudio(SesionEstudio sesionEstudio) {
		getSesionEstudios().remove(sesionEstudio);
		sesionEstudio.setMetodoEstudio(null);

		return sesionEstudio;
	}

}