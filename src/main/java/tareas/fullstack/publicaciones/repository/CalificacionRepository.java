package tareas.fullstack.publicaciones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tareas.fullstack.publicaciones.model.Calificacion;
import java.util.List;
import java.util.Optional;

public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {
    List<Calificacion> findByPublicacion_Id(Long publicacionId);
    Optional<Calificacion> findByPublicacion_IdAndUsuario(Long publicacionId, String usuario);
}
