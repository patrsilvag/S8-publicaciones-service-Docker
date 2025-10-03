package tareas.fullstack.publicaciones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tareas.fullstack.publicaciones.model.Comentario;
import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    List<Comentario> findByPublicacion_Id(Long publicacionId);
}
