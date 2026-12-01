package co.ue.edu.planes.entities;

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
	@GeneratedValue(strategy=GenerationType.IDENTITY)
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
}
