package tareas.fullstack.publicaciones.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tareas.fullstack.publicaciones.dto.PublicacionDTO;
import tareas.fullstack.publicaciones.model.Publicacion;
import tareas.fullstack.publicaciones.repository.PublicacionRepository;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PublicacionServicePerfTest {

    @Mock
    PublicacionRepository repository;

    @InjectMocks
    PublicacionService service;

    @Test
    @Timeout(value = 300, unit = TimeUnit.MILLISECONDS)
    void list_debeResponderRapido() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of(new Publicacion(), new Publicacion()));

        // Act
        List<PublicacionDTO> out = service.list();

        // Assert
        assertThat(out).hasSize(2);
    }
}
