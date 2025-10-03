package tareas.fullstack.publicaciones.service;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tareas.fullstack.publicaciones.model.Calificacion;
import tareas.fullstack.publicaciones.model.Publicacion;
import tareas.fullstack.publicaciones.dto.CalificacionDTO;
import tareas.fullstack.publicaciones.dto.CreateCalificacionDTO;
import tareas.fullstack.publicaciones.dto.UpdateCalificacionDTO;
import tareas.fullstack.publicaciones.repository.CalificacionRepository;
import tareas.fullstack.publicaciones.repository.PublicacionRepository;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@Transactional
public class CalificacionService {

    private final CalificacionRepository calificacionRepository;
    private final PublicacionRepository publicacionRepository;

    public CalificacionService(CalificacionRepository calificacionRepository, PublicacionRepository publicacionRepository) {
        this.calificacionRepository = calificacionRepository;
        this.publicacionRepository = publicacionRepository;
    }
    @Transactional(readOnly = true)
    public List<CalificacionDTO> listByPublicacion(Long publicacionId) {
        return calificacionRepository.findByPublicacion_Id(publicacionId).stream().map(this::toDto).collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public CalificacionDTO get(Long id) {
        Calificacion e = calificacionRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Calificación no encontrada"));
        return toDto(e);
    }
    public CalificacionDTO create(CreateCalificacionDTO dto) {
        Publicacion pub = publicacionRepository.findById(dto.getPublicacionId()).orElseThrow(() -> new NoSuchElementException("Publicación no encontrada"));
        calificacionRepository.findByPublicacion_IdAndUsuario(dto.getPublicacionId(), dto.getUsuario())
                .ifPresent(c -> { throw new DataIntegrityViolationException("El usuario ya calificó esta publicación"); });
        Calificacion e = new Calificacion();
        e.setPublicacion(pub);
        e.setPuntuacion(dto.getPuntuacion());
        e.setUsuario(dto.getUsuario());
        e.setFecha(dto.getFecha());
        return toDto(calificacionRepository.save(e));
    }
    public CalificacionDTO update(Long id, UpdateCalificacionDTO dto) {
        Calificacion e = calificacionRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Calificación no encontrada"));
        e.setPuntuacion(dto.getPuntuacion());
        e.setUsuario(dto.getUsuario());
        e.setFecha(dto.getFecha());
        return toDto(calificacionRepository.save(e));
    }
    public CalificacionDTO delete(Long id) {
        Calificacion e = calificacionRepository.findById(id).orElseThrow(() -> new java.util.NoSuchElementException("Calificacion no encontrada"));
        CalificacionDTO d = toDto(e);
        calificacionRepository.deleteById(id);
        return d;
    }

    private CalificacionDTO toDto(Calificacion e) {
        CalificacionDTO d = new CalificacionDTO();
        d.setId(e.getId());
        d.setPublicacionId(e.getPublicacion().getId());
        d.setPuntuacion(e.getPuntuacion());
        d.setUsuario(e.getUsuario());
        d.setFecha(e.getFecha());
        return d;
    }
}
