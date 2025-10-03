package tareas.fullstack.publicaciones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tareas.fullstack.publicaciones.model.Publicacion;

public interface PublicacionRepository extends JpaRepository<Publicacion, Long> {
}
