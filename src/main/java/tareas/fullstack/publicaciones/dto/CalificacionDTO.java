package tareas.fullstack.publicaciones.dto;


import jakarta.validation.constraints.*;
import java.time.LocalDate;


public class CalificacionDTO {
    private Long id;
    private Long publicacionId;
    @Min(1) @Max(5)
    private Integer puntuacion;
    private String usuario;
    private LocalDate fecha;
    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPublicacionId() { return publicacionId; }
    public void setPublicacionId(Long publicacionId) { this.publicacionId = publicacionId; }
    public Integer getPuntuacion() { return puntuacion; }
    public void setPuntuacion(Integer puntuacion) { this.puntuacion = puntuacion; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
