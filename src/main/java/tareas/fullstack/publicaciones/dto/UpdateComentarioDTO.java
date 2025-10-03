package tareas.fullstack.publicaciones.dto;


import jakarta.validation.constraints.*;
import java.time.LocalDate;


public class UpdateComentarioDTO {
    @NotBlank @Size(max=100)
    private String usuario;
    @NotBlank
    private String texto;
    @NotNull
    private LocalDate fecha;
    // getters/setters
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
