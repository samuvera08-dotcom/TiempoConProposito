package co.ue.edu.entities;

import java.io.Serializable;


import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;


/**
 * The persistent class for the objetivo_plan database table.
 * 
 */
@Entity
@Table(name="objetivo_plan")
@NamedQuery(name="ObjetivoPlan.findAll", query="SELECT o FROM ObjetivoPlan o")
public class ObjetivoPlan implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="objetivo_id")
	private long objetivoId;

	private String descripcion;

	private String estado;

	//bi-directional many-to-one association to PlanEstudio
	@ManyToOne
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)//lea la relación del post
@JoinColumn(name="p_id")
	private PlanEstudio planEstudio;

	public ObjetivoPlan() {
	}

	public long getObjetivoId() {
		return this.objetivoId;
	}

	public void setObjetivoId(long objetivoId) {
		this.objetivoId = objetivoId;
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

	public PlanEstudio getPlanEstudio() {
		return this.planEstudio;
	}

	public void setPlanEstudio(PlanEstudio planEstudio) {
		this.planEstudio = planEstudio;
	}

}