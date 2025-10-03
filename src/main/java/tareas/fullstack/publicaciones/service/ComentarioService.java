package tareas.fullstack.publicaciones.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tareas.fullstack.publicaciones.model.Comentario;
import tareas.fullstack.publicaciones.model.Publicacion;
import tareas.fullstack.publicaciones.dto.ComentarioDTO;
import tareas.fullstack.publicaciones.dto.CreateComentarioDTO;
import tareas.fullstack.publicaciones.dto.UpdateComentarioDTO;
import tareas.fullstack.publicaciones.repository.ComentarioRepository;
import tareas.fullstack.publicaciones.repository.PublicacionRepository;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@Transactional
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final PublicacionRepository publicacionRepository;

    public ComentarioService(ComentarioRepository comentarioRepository, PublicacionRepository publicacionRepository) {
        this.comentarioRepository = comentarioRepository;
        this.publicacionRepository = publicacionRepository;
    }
    @Transactional(readOnly = true)
    public List<ComentarioDTO> listByPublicacion(Long publicacionId) {
        return comentarioRepository.findByPublicacion_Id(publicacionId).stream().map(this::toDto).collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public ComentarioDTO get(Long id) {
        Comentario e = comentarioRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Comentario no encontrado"));
        return toDto(e);
    }
    public ComentarioDTO create(CreateComentarioDTO dto) {
        Publicacion pub = publicacionRepository.findById(dto.getPublicacionId()).orElseThrow(() -> new NoSuchElementException("Publicación no encontrada"));
        Comentario e = new Comentario();
        e.setPublicacion(pub);
        e.setUsuario(dto.getUsuario());
        e.setTexto(dto.getTexto());
        e.setFecha(dto.getFecha());
        return toDto(comentarioRepository.save(e));
    }
    public ComentarioDTO update(Long id, UpdateComentarioDTO dto) {
        Comentario e = comentarioRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Comentario no encontrado"));
        e.setUsuario(dto.getUsuario());
        e.setTexto(dto.getTexto());
        e.setFecha(dto.getFecha());
        return toDto(comentarioRepository.save(e));
    }
    public ComentarioDTO delete(Long id) {
        Comentario e = comentarioRepository.findById(id).orElseThrow(() -> new java.util.NoSuchElementException("Comentario no encontrada"));
        ComentarioDTO d = toDto(e);
        comentarioRepository.deleteById(id);
        return d;
    }

    private ComentarioDTO toDto(Comentario e) {
        ComentarioDTO d = new ComentarioDTO();
        d.setId(e.getId());
        d.setPublicacionId(e.getPublicacion().getId());
        d.setUsuario(e.getUsuario());
        d.setTexto(e.getTexto());
        d.setFecha(e.getFecha());
        return d;
    }
}
