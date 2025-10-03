package tareas.fullstack.publicaciones.dto;


import jakarta.validation.constraints.*;
import java.time.LocalDate;


public class CreateComentarioDTO {
    @NotNull
    private Long publicacionId;
    @NotBlank @Size(max=100)
    private String usuario;
    @NotBlank
    private String texto;
    @NotNull
    private LocalDate fecha;
    // getters/setters
    public Long getPublicacionId() { return publicacionId; }
    public void setPublicacionId(Long publicacionId) { this.publicacionId = publicacionId; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
