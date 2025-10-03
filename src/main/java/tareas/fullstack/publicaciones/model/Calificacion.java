package tareas.fullstack.publicaciones.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "CALIFICACION",
       uniqueConstraints = {
           @UniqueConstraint(name = "UK_CALIFICACION_UNICA", columnNames = {"PUBLICACION_ID","USUARIO"})
       })
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PUBLICACION_ID", nullable = false,
            foreignKey = @ForeignKey(name = "FK_CALIFICACION_PUBLICACION"))
    private Publicacion publicacion;

    @Column(name = "PUNTUACION", nullable = false)
    private Integer puntuacion;

    @Column(name = "USUARIO", nullable = false, length = 100)
    private String usuario;

    @Column(name = "FECHA", nullable = false)
    private LocalDate fecha;

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Publicacion getPublicacion() { return publicacion; }
    public void setPublicacion(Publicacion publicacion) { this.publicacion = publicacion; }
    public Integer getPuntuacion() { return puntuacion; }
    public void setPuntuacion(Integer puntuacion) { this.puntuacion = puntuacion; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Calificacion)) return false;
        Calificacion that = (Calificacion) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
