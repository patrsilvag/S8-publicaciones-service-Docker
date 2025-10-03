package tareas.fullstack.publicaciones.dto;


import jakarta.validation.constraints.*;
import java.time.LocalDate;


public class CreateCalificacionDTO {
    @NotNull
    private Long publicacionId;
    @NotNull @Min(1) @Max(5)
    private Integer puntuacion;
    @NotBlank @Size(max=100)
    private String usuario;
    @NotNull
    private LocalDate fecha;
    // getters/setters
    public Long getPublicacionId() { return publicacionId; }
    public void setPublicacionId(Long publicacionId) { this.publicacionId = publicacionId; }
    public Integer getPuntuacion() { return puntuacion; }
    public void setPuntuacion(Integer puntuacion) { this.puntuacion = puntuacion; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
