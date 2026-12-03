package co.edu.ue.entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the plan_estudio database table.
 * 
 */
@Entity
@Table(name="plan_estudio")
@NamedQuery(name="PlanEstudio.findAll", query="SELECT p FROM PlanEstudio p")
public class PlanEstudio implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="p_id")
	private long pId;

	@Column(name="mat_id")
	private java.math.BigInteger matId;

	@Column(name="p_estado")
	private String pEstado;

	@Temporal(TemporalType.DATE)
	@Column(name="p_fecha_inicio")
	private Date pFechaInicio;

	@Temporal(TemporalType.DATE)
	@Column(name="p_fecha_limite")
	private Date pFechaLimite;

	@Column(name="p_prioridad")
	private String pPrioridad;

	//bi-directional many-to-one association to Entregable
	@OneToMany(mappedBy="planEstudio")
	private List<Entregable> entregables;

	//bi-directional many-to-one association to ObjetivoPlan
	@OneToMany(mappedBy="planEstudio")
	private List<ObjetivoPlan> objetivoPlans;

	//bi-directional many-to-one association to Tarea
	@OneToMany(mappedBy="planEstudio")
	private List<Tarea> tareas;

	public PlanEstudio() {
	}

	public long getPId() {
		return this.pId;
	}

	public void setPId(long pId) {
		this.pId = pId;
	}

	public java.math.BigInteger getMatId() {
		return this.matId;
	}

	public void setMatId(java.math.BigInteger matId) {
		this.matId = matId;
	}

	public String getPEstado() {
		return this.pEstado;
	}

	public void setPEstado(String pEstado) {
		this.pEstado = pEstado;
	}

	public Date getPFechaInicio() {
		return this.pFechaInicio;
	}

	public void setPFechaInicio(Date pFechaInicio) {
		this.pFechaInicio = pFechaInicio;
	}

	public Date getPFechaLimite() {
		return this.pFechaLimite;
	}

	public void setPFechaLimite(Date pFechaLimite) {
		this.pFechaLimite = pFechaLimite;
	}

	public String getPPrioridad() {
		return this.pPrioridad;
	}

	public void setPPrioridad(String pPrioridad) {
		this.pPrioridad = pPrioridad;
	}

	public List<Entregable> getEntregables() {
		return this.entregables;
	}

	public void setEntregables(List<Entregable> entregables) {
		this.entregables = entregables;
	}

	public Entregable addEntregable(Entregable entregable) {
		getEntregables().add(entregable);
		entregable.setPlanEstudio(this);

		return entregable;
	}

	public Entregable removeEntregable(Entregable entregable) {
		getEntregables().remove(entregable);
		entregable.setPlanEstudio(null);

		return entregable;
	}

	public List<ObjetivoPlan> getObjetivoPlans() {
		return this.objetivoPlans;
	}

	public void setObjetivoPlans(List<ObjetivoPlan> objetivoPlans) {
		this.objetivoPlans = objetivoPlans;
	}

	public ObjetivoPlan addObjetivoPlan(ObjetivoPlan objetivoPlan) {
		getObjetivoPlans().add(objetivoPlan);
		objetivoPlan.setPlanEstudio(this);

		return objetivoPlan;
	}

	public ObjetivoPlan removeObjetivoPlan(ObjetivoPlan objetivoPlan) {
		getObjetivoPlans().remove(objetivoPlan);
		objetivoPlan.setPlanEstudio(null);

		return objetivoPlan;
	}

	public List<Tarea> getTareas() {
		return this.tareas;
	}

	public void setTareas(List<Tarea> tareas) {
		this.tareas = tareas;
	}

	public Tarea addTarea(Tarea tarea) {
		getTareas().add(tarea);
		tarea.setPlanEstudio(this);

		return tarea;
	}

	public Tarea removeTarea(Tarea tarea) {
		getTareas().remove(tarea);
		tarea.setPlanEstudio(null);

		return tarea;
	}

}