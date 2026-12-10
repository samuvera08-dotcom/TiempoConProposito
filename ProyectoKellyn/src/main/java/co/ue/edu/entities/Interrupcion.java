package co.ue.edu.entities;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the interrupcion database table.
 * 
 */
@Entity
@NamedQuery(name="Interrupcion.findAll", query="SELECT i FROM Interrupcion i")
public class Interrupcion implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="interrupcion_id")
	private long interrupcionId;

	private int minutos;

	private String motivo;

	//bi-directional many-to-one association to SesionEstudio
	@ManyToOne
@JoinColumn(name="ses_id")
	private SesionEstudio sesionEstudio;

	public Interrupcion() {
	}

	public long getInterrupcionId() {
		return this.interrupcionId;
	}

	public void setInterrupcionId(long interrupcionId) {
		this.interrupcionId = interrupcionId;
	}

	public int getMinutos() {
		return this.minutos;
	}

	public void setMinutos(int minutos) {
		this.minutos = minutos;
	}

	public String getMotivo() {
		return this.motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public SesionEstudio getSesionEstudio() {
		return this.sesionEstudio;
	}

	public void setSesionEstudio(SesionEstudio sesionEstudio) {
		this.sesionEstudio = sesionEstudio;
	}

}