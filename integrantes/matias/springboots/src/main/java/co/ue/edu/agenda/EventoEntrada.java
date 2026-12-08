package co.ue.edu.agenda;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonCreator;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// Clase que recibe los datos que ingresa el usuario
public class EventoEntrada {

    // NotBlank evita que el titulo este vacio
    @NotBlank
    private String evTitulo;

    // La descripcion del evento es opcional
    private String evDescripcion;

    // NotNull indica que la hora de inicio es obligatoria
    @NotNull
    private LocalTime evHoraInicio;

    // Hora en la que termina el evento
    @NotNull
    private LocalTime evHoraFin;

    // Fecha en la que se realizara el evento
    @NotNull
    private LocalDate evFecha;

    // Identificadores de otras tablas relacionadas
    private Long areaId;
    private Long categoriaId;
    private boolean categoriaIndicada;
    private Long lugarId;
    private boolean lugarIndicado;

    // Constructor vacio
    public EventoEntrada() {

    }

    // Constructor con parametros para recibir los datos del evento
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    public EventoEntrada(String evTitulo, String evDescripcion,
            LocalTime evHoraInicio, LocalTime evHoraFin,
            LocalDate evFecha, Long areaId,
            Long categoriaId, Long lugarId) {

        this.evTitulo = evTitulo;
        this.evDescripcion = evDescripcion;
        this.evHoraInicio = evHoraInicio;
        this.evHoraFin = evHoraFin;
        this.evFecha = evFecha;
        this.areaId = areaId;
        setCategoriaId(categoriaId);
        setLugarId(lugarId);
    }

    // Getters y setters para obtener y modificar los datos

    public String getEvTitulo() {
        return evTitulo;
    }

    public void setEvTitulo(String evTitulo) {
        this.evTitulo = evTitulo;
    }

    public String getEvDescripcion() {
        return evDescripcion;
    }

    public void setEvDescripcion(String evDescripcion) {
        this.evDescripcion = evDescripcion;
    }

    public LocalTime getEvHoraInicio() {
        return evHoraInicio;
    }

    public void setEvHoraInicio(LocalTime evHoraInicio) {
        this.evHoraInicio = evHoraInicio;
    }

    public LocalTime getEvHoraFin() {
        return evHoraFin;
    }

    public void setEvHoraFin(LocalTime evHoraFin) {
        this.evHoraFin = evHoraFin;
    }

    public LocalDate getEvFecha() {
        return evFecha;
    }

    public void setEvFecha(LocalDate evFecha) {
        this.evFecha = evFecha;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
        this.categoriaIndicada = true;
    }

    // Si se omite el campo al editar, el evento conserva su categoria.
    public boolean tieneCategoriaIndicada() {
        return categoriaIndicada;
    }

    public Long getLugarId() {
        return lugarId;
    }

    public void setLugarId(Long lugarId) {
        this.lugarId = lugarId;
        this.lugarIndicado = true;
    }

    public boolean tieneLugarIndicado() {
        return lugarIndicado;
    }
}
