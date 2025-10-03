package tareas.fullstack.publicaciones.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tareas.fullstack.publicaciones.model.Publicacion;
import tareas.fullstack.publicaciones.dto.PublicacionDTO;
import tareas.fullstack.publicaciones.dto.CreatePublicacionDTO;
import tareas.fullstack.publicaciones.dto.UpdatePublicacionDTO;
import tareas.fullstack.publicaciones.repository.PublicacionRepository;
import java.util.NoSuchElementException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PublicacionService {

    private final PublicacionRepository repository;

    public PublicacionService(PublicacionRepository repository) {
        this.repository = repository;
    }
    @Transactional(readOnly = true)
    public List<PublicacionDTO> list() {
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public PublicacionDTO get(Long id) {
        Publicacion entity = repository.findById(id).orElseThrow(() -> new NoSuchElementException("Publicación no encontrada"));
        return toDto(entity);
    }
    public PublicacionDTO create(CreatePublicacionDTO dto) {
        Publicacion e = new Publicacion();
        e.setTitulo(dto.getTitulo());
        e.setCreador(dto.getCreador());
        e.setContenido(dto.getContenido());
        e.setFecha(dto.getFecha());
        return toDto(repository.save(e));
    }
    public PublicacionDTO update(Long id, UpdatePublicacionDTO dto) {
        Publicacion e = repository.findById(id).orElseThrow(() -> new NoSuchElementException("Publicación no encontrada"));
        e.setTitulo(dto.getTitulo());
        e.setCreador(dto.getCreador());
        e.setContenido(dto.getContenido());
        e.setFecha(dto.getFecha());
        return toDto(repository.save(e));
    }
    public PublicacionDTO delete(Long id) {
        Publicacion e = repository.findById(id).orElseThrow(() -> new java.util.NoSuchElementException("Publicacion no encontrada"));
        PublicacionDTO d = toDto(e);
        repository.deleteById(id);
        return d;
    }

    private PublicacionDTO toDto(Publicacion e) {
        PublicacionDTO d = new PublicacionDTO();
        d.setId(e.getId());
        d.setTitulo(e.getTitulo());
        d.setCreador(e.getCreador());
        d.setContenido(e.getContenido());
        d.setFecha(e.getFecha());
        return d;
    }
}
