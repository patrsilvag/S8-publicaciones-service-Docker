package tareas.fullstack.publicaciones.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tareas.fullstack.publicaciones.dto.PublicacionDTO;
import tareas.fullstack.publicaciones.dto.CreatePublicacionDTO;
import tareas.fullstack.publicaciones.dto.UpdatePublicacionDTO;
import tareas.fullstack.publicaciones.service.PublicacionService;

import java.util.List;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;

import tareas.fullstack.publicaciones.hateoas.HateoasLinks;

@RestController
@RequestMapping("/publicaciones")
public class PublicacionController {

    private final PublicacionService service;

    public PublicacionController(PublicacionService service) {
        this.service = service;
    }

    // GET base (lista)
    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<PublicacionDTO>>> list() {
        List<PublicacionDTO> datos = service.list(); // mismo método que ya usas en tu service
        return ResponseEntity.ok(HateoasLinks.publicaciones(datos));
    }

    // POST base (crear)
    @PostMapping
    public ResponseEntity<EntityModel<PublicacionDTO>> create(@RequestBody @Valid CreatePublicacionDTO dto) {
        PublicacionDTO creado = service.create(dto);
        return ResponseEntity
                .created(HateoasLinks.locationPublicacion(creado.getId()))
                .body(HateoasLinks.publicacion(creado));
    }

    // PUT /{id}
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<PublicacionDTO>> update(@PathVariable Long id,
            @RequestBody @Valid UpdatePublicacionDTO dto) {
        PublicacionDTO actualizado = service.update(id, dto);
        return ResponseEntity.ok(HateoasLinks.publicacion(actualizado));
    }

    // DELETE /{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<EntityModel<PublicacionDTO>> delete(@PathVariable Long id) {
        PublicacionDTO eliminado = service.delete(id);
        return ResponseEntity.ok(HateoasLinks.publicacion(eliminado));
    }
}
