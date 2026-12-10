package co.ue.edu.entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the accion_mejora database table.
 * 
 */
@Entity
@Table(name="accion_mejora")
@NamedQuery(name="AccionMejora.findAll", query="SELECT a FROM AccionMejora a")
public class AccionMejora implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="accion_id")
	private long accionId;

	private String descripcion;

	private String estado;

	@Temporal(TemporalType.DATE)
	@Column(name="fecha_objetivo")
	private Date fechaObjetivo;

	//bi-directional many-to-one association to RevisionSemanal
	@ManyToOne
@JoinColumn(name="revision_id")
	private RevisionSemanal revisionSemanal;

	public AccionMejora() {
	}

	public long getAccionId() {
		return this.accionId;
	}

	public void setAccionId(long accionId) {
		this.accionId = accionId;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaObjetivo() {
		return this.fechaObjetivo;
	}

	public void setFechaObjetivo(Date fechaObjetivo) {
		this.fechaObjetivo = fechaObjetivo;
	}

	public RevisionSemanal getRevisionSemanal() {
		return this.revisionSemanal;
	}

	public void setRevisionSemanal(RevisionSemanal revisionSemanal) {
		this.revisionSemanal = revisionSemanal;
	}

}