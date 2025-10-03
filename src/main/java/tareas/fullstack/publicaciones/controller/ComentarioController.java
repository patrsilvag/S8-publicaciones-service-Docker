package tareas.fullstack.publicaciones.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tareas.fullstack.publicaciones.dto.ComentarioDTO;
import tareas.fullstack.publicaciones.dto.CreateComentarioDTO;
import tareas.fullstack.publicaciones.dto.UpdateComentarioDTO;
import tareas.fullstack.publicaciones.service.ComentarioService;

import java.util.List;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import tareas.fullstack.publicaciones.hateoas.HateoasLinks;

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {

    private final ComentarioService service;

    public ComentarioController(ComentarioService service) {
        this.service = service;
    }

    @GetMapping("/publicacion/{publicacionId}")
    public CollectionModel<EntityModel<ComentarioDTO>> byPublicacion(@PathVariable Long publicacionId) {
        List<ComentarioDTO> datos = service.listByPublicacion(publicacionId);
        // colección con self al propio endpoint por publicacionId
        return CollectionModel.of(
                datos.stream().map(HateoasLinks::comentario).toList(),
                linkTo(methodOn(ComentarioController.class).byPublicacion(publicacionId)).withSelfRel());
    }

    @GetMapping("/{id}")
    public EntityModel<ComentarioDTO> get(@PathVariable Long id) {
        ComentarioDTO dto = service.get(id);
        return HateoasLinks.comentario(dto);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EntityModel<ComentarioDTO> create(@RequestBody @Valid CreateComentarioDTO dto) {
        ComentarioDTO creado = service.create(dto);
        return HateoasLinks.comentario(creado);
    }

    @PutMapping("/{id}")
    public EntityModel<ComentarioDTO> update(@PathVariable Long id, @RequestBody @Valid UpdateComentarioDTO dto) {
        ComentarioDTO actualizado = service.update(id, dto);
        return HateoasLinks.comentario(actualizado);
    }

    @DeleteMapping("/{id}")
    public EntityModel<ComentarioDTO> delete(@PathVariable Long id) {
        ComentarioDTO eliminado = service.delete(id);
        return HateoasLinks.comentario(eliminado);
    }
}
