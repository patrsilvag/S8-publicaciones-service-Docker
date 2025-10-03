package tareas.fullstack.publicaciones.hateoas;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import tareas.fullstack.publicaciones.controller.PublicacionController;
import tareas.fullstack.publicaciones.controller.ComentarioController;
import tareas.fullstack.publicaciones.controller.CalificacionController;

import tareas.fullstack.publicaciones.dto.PublicacionDTO;
import tareas.fullstack.publicaciones.dto.ComentarioDTO;
import tareas.fullstack.publicaciones.dto.CalificacionDTO;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

public class HateoasLinks {

    // ---------- PUBLICACIONES ----------
    public static EntityModel<PublicacionDTO> publicacion(PublicacionDTO d) {
        return EntityModel.of(
                d,
                linkTo(PublicacionController.class).withRel("collection"),
                linkTo(PublicacionController.class).slash(d.getId()).withRel("update"),
                linkTo(PublicacionController.class).slash(d.getId()).withRel("delete"));
    }

    public static CollectionModel<EntityModel<PublicacionDTO>> publicaciones(List<PublicacionDTO> l) {
        return CollectionModel.of(
                l.stream().map(HateoasLinks::publicacion).collect(Collectors.toList()),
                linkTo(PublicacionController.class).withSelfRel(),
                linkTo(PublicacionController.class).withRel("create"));
    }

    public static URI locationPublicacion(Long id) {
        return linkTo(PublicacionController.class).slash(id).toUri();
    }

    // ---------- COMENTARIOS ----------
    public static EntityModel<ComentarioDTO> comentario(ComentarioDTO d) {
        return EntityModel.of(
                d,
                linkTo(ComentarioController.class).withRel("collection"),
                linkTo(ComentarioController.class).slash(d.getId()).withRel("update"),
                linkTo(ComentarioController.class).slash(d.getId()).withRel("delete"));
    }

    public static CollectionModel<EntityModel<ComentarioDTO>> comentarios(List<ComentarioDTO> l) {
        return CollectionModel.of(
                l.stream().map(HateoasLinks::comentario).collect(Collectors.toList()),
                linkTo(ComentarioController.class).withSelfRel(),
                linkTo(ComentarioController.class).withRel("create"));
    }

    public static URI locationComentario(Long id) {
        return linkTo(ComentarioController.class).slash(id).toUri();
    }

    // ---------- CALIFICACIONES ----------
    public static EntityModel<CalificacionDTO> calificacion(CalificacionDTO d) {
        return EntityModel.of(
                d,
                linkTo(CalificacionController.class).withRel("collection"),
                linkTo(CalificacionController.class).slash(d.getId()).withRel("update"),
                linkTo(CalificacionController.class).slash(d.getId()).withRel("delete"));
    }

    public static CollectionModel<EntityModel<CalificacionDTO>> calificaciones(List<CalificacionDTO> l) {
        return CollectionModel.of(
                l.stream().map(HateoasLinks::calificacion).collect(Collectors.toList()),
                linkTo(CalificacionController.class).withSelfRel(),
                linkTo(CalificacionController.class).withRel("create"));
    }

    public static URI locationCalificacion(Long id) {
        return linkTo(CalificacionController.class).slash(id).toUri();
    }
}
