package co.ue.edu.agenda;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LugarEstudioEntrada {

    @NotBlank
    @Size(max = 150)
    private String nombre;

    @Size(max = 255)
    private String ubicacion;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
}
