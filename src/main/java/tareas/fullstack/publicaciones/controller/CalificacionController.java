package tareas.fullstack.publicaciones.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tareas.fullstack.publicaciones.dto.CalificacionDTO;
import tareas.fullstack.publicaciones.dto.CreateCalificacionDTO;
import tareas.fullstack.publicaciones.dto.UpdateCalificacionDTO;
import tareas.fullstack.publicaciones.service.CalificacionService;

import java.util.List;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import tareas.fullstack.publicaciones.hateoas.HateoasLinks;

@RestController
@RequestMapping("/calificaciones")
public class CalificacionController {

    private final CalificacionService service;

    public CalificacionController(CalificacionService service) {
        this.service = service;
    }

    // GET por publicación (ajustado a service.listByPublicacion)
    @GetMapping("/publicacion/{publicacionId}")
    public CollectionModel<EntityModel<CalificacionDTO>> byPublicacion(@PathVariable Long publicacionId) {
        List<CalificacionDTO> datos = service.listByPublicacion(publicacionId);
        return CollectionModel.of(
                datos.stream().map(HateoasLinks::calificacion).toList(),
                linkTo(methodOn(CalificacionController.class).byPublicacion(publicacionId)).withSelfRel());
    }

    // GET por id (ajustado a service.get)
    @GetMapping("/{id}")
    public EntityModel<CalificacionDTO> get(@PathVariable Long id) {
        CalificacionDTO dto = service.get(id);
        return HateoasLinks.calificacion(dto);
    }

    // POST (mantengo @ResponseStatus para no tocar tu contrato)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EntityModel<CalificacionDTO> create(@RequestBody @Valid CreateCalificacionDTO dto) {
        CalificacionDTO creado = service.create(dto);
        return HateoasLinks.calificacion(creado);
    }

    // PUT /{id}
    @PutMapping("/{id}")
    public EntityModel<CalificacionDTO> update(@PathVariable Long id, @RequestBody @Valid UpdateCalificacionDTO dto) {
        CalificacionDTO actualizado = service.update(id, dto);
        return HateoasLinks.calificacion(actualizado);
    }

    // DELETE /{id}
    @DeleteMapping("/{id}")
    public EntityModel<CalificacionDTO> delete(@PathVariable Long id) {
        CalificacionDTO eliminado = service.delete(id);
        return HateoasLinks.calificacion(eliminado);
    }
}
