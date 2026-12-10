package co.ue.edu.entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;


/**
 * The persistent class for the entregable database table.
 * 
 */
@Entity
@NamedQuery(name="Entregable.findAll", query="SELECT e FROM Entregable e")
public class Entregable implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="entregable_id")
	private long entregableId;

	private String estado;

	@Temporal(TemporalType.DATE)
	@Column(name="fecha_entrega")
	private Date fechaEntrega;

	private String titulo;

	//bi-directional many-to-one association to PlanEstudio
	@ManyToOne
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)//lea la relación del post
@JoinColumn(name="p_id")
	private PlanEstudio planEstudio;

	public Entregable() {
	}

	public long getEntregableId() {
		return this.entregableId;
	}

	public void setEntregableId(long entregableId) {
		this.entregableId = entregableId;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaEntrega() {
		return this.fechaEntrega;
	}

	public void setFechaEntrega(Date fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}

	public String getTitulo() {
		return this.titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public PlanEstudio getPlanEstudio() {
		return this.planEstudio;
	}

	public void setPlanEstudio(PlanEstudio planEstudio) {
		this.planEstudio = planEstudio;
	}

}