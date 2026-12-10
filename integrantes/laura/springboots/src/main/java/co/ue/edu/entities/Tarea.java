package co.ue.edu.entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;


/**
 * The persistent class for the tarea database table.
 * 
 */
@Entity
@NamedQuery(name="Tarea.findAll", query="SELECT t FROM Tarea t")
public class Tarea implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="tarea_id")
	private long tareaId;

	private String estado;

	@Temporal(TemporalType.DATE)
	@Column(name="fecha_limite")
	private Date fechaLimite;

	private String prioridad;

	private String titulo;

	//bi-directional many-to-one association to Subtarea
	@OneToMany(mappedBy="tarea")
	private List<Subtarea> subtareas;

	//bi-directional many-to-one association to PlanEstudio
	@ManyToOne
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)//lea la relación del post
@JoinColumn(name="p_id")
	private PlanEstudio planEstudio;

	public Tarea() {
	}

	public long getTareaId() {
		return this.tareaId;
	}

	public void setTareaId(long tareaId) {
		this.tareaId = tareaId;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaLimite() {
		return this.fechaLimite;
	}

	public void setFechaLimite(Date fechaLimite) {
		this.fechaLimite = fechaLimite;
	}

	public String getPrioridad() {
		return this.prioridad;
	}

	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}

	public String getTitulo() {
		return this.titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public List<Subtarea> getSubtareas() {
		return this.subtareas;
	}

	public void setSubtareas(List<Subtarea> subtareas) {
		this.subtareas = subtareas;
	}

	public Subtarea addSubtarea(Subtarea subtarea) {
		getSubtareas().add(subtarea);
		subtarea.setTarea(this);

		return subtarea;
	}

	public Subtarea removeSubtarea(Subtarea subtarea) {
		getSubtareas().remove(subtarea);
		subtarea.setTarea(null);

		return subtarea;
	}

	public PlanEstudio getPlanEstudio() {
		return this.planEstudio;
	}

	public void setPlanEstudio(PlanEstudio planEstudio) {
		this.planEstudio = planEstudio;
	}

}