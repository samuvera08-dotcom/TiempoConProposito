package co.ue.edu.entities;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;


/**
 * The persistent class for the subtarea database table.
 * 
 */
@Entity
@NamedQuery(name="Subtarea.findAll", query="SELECT s FROM Subtarea s")
public class Subtarea implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="subtarea_id")
	private long subtareaId;

	private String estado;

	private String titulo;

	//bi-directional many-to-one association to Tarea
	@ManyToOne
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)//lea la relación del post
@JoinColumn(name="tarea_id")
	private Tarea tarea;

	public Subtarea() {
	}

	public long getSubtareaId() {
		return this.subtareaId;
	}

	public void setSubtareaId(long subtareaId) {
		this.subtareaId = subtareaId;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getTitulo() {
		return this.titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Tarea getTarea() {
		return this.tarea;
	}

	public void setTarea(Tarea tarea) {
		this.tarea = tarea;
	}

}