package co.ue.edu.entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the sesion_estudio database table.
 * 
 */
@Entity
@Table(name="sesion_estudio")
@NamedQuery(name="SesionEstudio.findAll", query="SELECT s FROM SesionEstudio s")
public class SesionEstudio implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="ses_id")
	private long sesId;

	@Column(name="ev_id")
	private java.math.BigInteger evId;

	@Column(name="minutos_reales")
	private int minutosReales;

	@Column(name="p_id")
	private java.math.BigInteger pId;

	@Column(name="ses_estado")
	private String sesEstado;

	@Column(name="ses_tema")
	private String sesTema;

	//bi-directional many-to-one association to Interrupcion
	@OneToMany(mappedBy="sesionEstudio")
	private List<Interrupcion> interrupcions;

	//bi-directional many-to-one association to MetodoEstudio
	@ManyToOne
@JoinColumn(name="metodo_id")
	private MetodoEstudio metodoEstudio;

	public SesionEstudio() {
	}

	public long getSesId() {
		return this.sesId;
	}

	public void setSesId(long sesId) {
		this.sesId = sesId;
	}

	public java.math.BigInteger getEvId() {
		return this.evId;
	}

	public void setEvId(java.math.BigInteger evId) {
		this.evId = evId;
	}

	public int getMinutosReales() {
		return this.minutosReales;
	}

	public void setMinutosReales(int minutosReales) {
		this.minutosReales = minutosReales;
	}

	public java.math.BigInteger getPId() {
		return this.pId;
	}

	public void setPId(java.math.BigInteger pId) {
		this.pId = pId;
	}

	public String getSesEstado() {
		return this.sesEstado;
	}

	public void setSesEstado(String sesEstado) {
		this.sesEstado = sesEstado;
	}

	public String getSesTema() {
		return this.sesTema;
	}

	public void setSesTema(String sesTema) {
		this.sesTema = sesTema;
	}

	public List<Interrupcion> getInterrupcions() {
		return this.interrupcions;
	}

	public void setInterrupcions(List<Interrupcion> interrupcions) {
		this.interrupcions = interrupcions;
	}

	public Interrupcion addInterrupcion(Interrupcion interrupcion) {
		getInterrupcions().add(interrupcion);
		interrupcion.setSesionEstudio(this);

		return interrupcion;
	}

	public Interrupcion removeInterrupcion(Interrupcion interrupcion) {
		getInterrupcions().remove(interrupcion);
		interrupcion.setSesionEstudio(null);

		return interrupcion;
	}

	public MetodoEstudio getMetodoEstudio() {
		return this.metodoEstudio;
	}

	public void setMetodoEstudio(MetodoEstudio metodoEstudio) {
		this.metodoEstudio = metodoEstudio;
	}

}