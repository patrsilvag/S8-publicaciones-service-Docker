package tareas.fullstack.publicaciones.dto;


import jakarta.validation.constraints.*;
import java.time.LocalDate;


public class UpdatePublicacionDTO {
    @NotBlank @Size(max=200)
    private String titulo;
    @NotBlank @Size(max=100)
    private String creador;
    @NotBlank
    private String contenido;
    @NotNull
    private LocalDate fecha;
    // getters/setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCreador() { return creador; }
    public void setCreador(String creador) { this.creador = creador; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
