package co.ue.edu.entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the revision_semanal database table.
 * 
 */
@Entity
@Table(name="revision_semanal")
@NamedQuery(name="RevisionSemanal.findAll", query="SELECT r FROM RevisionSemanal r")
public class RevisionSemanal implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="revision_id")
	private long revisionId;

	@Lob
	private String balance;

	@Temporal(TemporalType.DATE)
	@Column(name="semana_inicio")
	private Date semanaInicio;

	@Column(name="us_id")
	private java.math.BigInteger usId;

	//bi-directional many-to-one association to AccionMejora
	@OneToMany(mappedBy="revisionSemanal")
	private List<AccionMejora> accionMejoras;

	public RevisionSemanal() {
	}

	public long getRevisionId() {
		return this.revisionId;
	}

	public void setRevisionId(long revisionId) {
		this.revisionId = revisionId;
	}

	public String getBalance() {
		return this.balance;
	}

	public void setBalance(String balance) {
		this.balance = balance;
	}

	public Date getSemanaInicio() {
		return this.semanaInicio;
	}

	public void setSemanaInicio(Date semanaInicio) {
		this.semanaInicio = semanaInicio;
	}

	public java.math.BigInteger getUsId() {
		return this.usId;
	}

	public void setUsId(java.math.BigInteger usId) {
		this.usId = usId;
	}

	public List<AccionMejora> getAccionMejoras() {
		return this.accionMejoras;
	}

	public void setAccionMejoras(List<AccionMejora> accionMejoras) {
		this.accionMejoras = accionMejoras;
	}

	public AccionMejora addAccionMejora(AccionMejora accionMejora) {
		getAccionMejoras().add(accionMejora);
		accionMejora.setRevisionSemanal(this);

		return accionMejora;
	}

	public AccionMejora removeAccionMejora(AccionMejora accionMejora) {
		getAccionMejoras().remove(accionMejora);
		accionMejora.setRevisionSemanal(null);

		return accionMejora;
	}

}