package tareas.fullstack.publicaciones.dto;


import java.time.LocalDate;


public class PublicacionDTO {
    private Long id;
    private String titulo;
    private String creador;
    private String contenido;
    private LocalDate fecha;
    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCreador() { return creador; }
    public void setCreador(String creador) { this.creador = creador; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
