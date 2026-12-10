package co.ue.edu.recursos;

import jakarta.persistence.*;

@Entity
@Table(name = "recurso_estudio")
public class RecursoEstudioEntitie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recurso_id")
    private Long id;

    @Column(name = "mat_id", nullable = false)
    private Long materiaId;

    @Column(name = "titulo", nullable = false, length = 150)
    private String titulo;

    @Column(name = "ubicacion", nullable = false, length = 500)
    private String ubicacion;

    public RecursoEstudioEntitie() {
    }

    public Long getId() {
        return id;
    }

    public Long getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(Long materiaId) {
        this.materiaId = materiaId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
}
