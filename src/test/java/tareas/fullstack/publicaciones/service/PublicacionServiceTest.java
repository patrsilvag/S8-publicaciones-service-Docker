package tareas.fullstack.publicaciones.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tareas.fullstack.publicaciones.dto.CreatePublicacionDTO;
import tareas.fullstack.publicaciones.dto.PublicacionDTO;
import tareas.fullstack.publicaciones.model.Publicacion;
import tareas.fullstack.publicaciones.repository.PublicacionRepository;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PublicacionServiceTest {

    @Mock
    PublicacionRepository repository;

    @InjectMocks
    PublicacionService service;

    private CreatePublicacionDTO nuevaPublicacion() {
        CreatePublicacionDTO dto = new CreatePublicacionDTO();
        dto.setTitulo("Guía Salud");
        dto.setCreador("Ana");
        dto.setContenido("Contenido");
        dto.setFecha(LocalDate.of(2025, 10, 1));
        return dto;
    }

    @Test
    @DisplayName("create: debe persistir entidad con campos del DTO")
    void create_debePersistirEntidadConCamposDelDTO() {
        // Arrange
        CreatePublicacionDTO dto = nuevaPublicacion();
        when(repository.save(any(Publicacion.class))).thenReturn(new Publicacion());

        // Act
        service.create(dto);

        // Assert: verificar los campos que se envían a persistir
        ArgumentCaptor<Publicacion> captor = ArgumentCaptor.forClass(Publicacion.class);
        verify(repository).save(captor.capture());
        Publicacion saved = captor.getValue();

        assertThat(saved.getId()).isNull();
        assertThat(saved.getTitulo()).isEqualTo("Guía Salud");
        assertThat(saved.getCreador()).isEqualTo("Ana");
        assertThat(saved.getContenido()).isEqualTo("Contenido");
        assertThat(saved.getFecha()).isEqualTo(LocalDate.of(2025, 10, 1));
    }

    @Test
    @DisplayName("create: debe devolver DTO con id asignado por el repositorio")
    void create_debeDevolverDTOConId() {
        // Arrange
        CreatePublicacionDTO dto = nuevaPublicacion();
        Publicacion persisted = new Publicacion();
        persisted.setId(100L);
        persisted.setTitulo(dto.getTitulo());
        persisted.setCreador(dto.getCreador());
        persisted.setContenido(dto.getContenido());
        persisted.setFecha(dto.getFecha());
        when(repository.save(any(Publicacion.class))).thenReturn(persisted);

        // Act
        PublicacionDTO out = service.create(dto);

        // Assert
        assertThat(out.getId()).isEqualTo(100L);
    }
}
