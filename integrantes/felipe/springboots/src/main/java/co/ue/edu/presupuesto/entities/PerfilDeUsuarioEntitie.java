package co.ue.edu.presupuesto.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class PerfilDeUsuarioEntitie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "us_id", nullable = false)
    private Long usId;

    @Column(name = "us_nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "us_apellido", nullable = false, length = 100)
    private String apellido;

    public Long getUsId() {
        return usId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
}
