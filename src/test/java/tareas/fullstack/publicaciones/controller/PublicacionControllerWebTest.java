package tareas.fullstack.publicaciones.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.hateoas.MediaTypes;
import org.springframework.hateoas.config.EnableHypermediaSupport;
import org.springframework.hateoas.config.EnableHypermediaSupport.HypermediaType;
import org.springframework.test.web.servlet.MockMvc;
import tareas.fullstack.publicaciones.dto.PublicacionDTO;
import tareas.fullstack.publicaciones.service.PublicacionService;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = PublicacionController.class)
@AutoConfigureMockMvc(addFilters = false)
// Habilita HAL en el slice MVC
@EnableHypermediaSupport(type = HypermediaType.HAL)

@Import(PublicacionControllerWebTest.TestConfig.class)
class PublicacionControllerWebTest {

    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;
    @Autowired
    PublicacionService publicacionService;

    static class TestConfig {
        @Bean
        PublicacionService publicacionServiceMock() {
            return Mockito.mock(PublicacionService.class);
        }
    }

    private PublicacionDTO dto(Long id, String titulo, String creador) {
        var p = new PublicacionDTO();
        p.setId(id);
        p.setTitulo(titulo);
        p.setCreador(creador);
        p.setContenido("contenido " + id);
        p.setFecha(LocalDate.of(2025, 10, 1));
        return p;
    }

    @Test
    @DisplayName("GET /publicaciones → 200 HAL con _links.self en la raíz")
    void listar_hal_conSelfEnRaiz() throws Exception {
        
        when(publicacionService.list()).thenReturn(
                List.of(dto(1L, "Guía de salud", "Ana"), dto(2L, "Bienestar", "Luis")));

        mockMvc.perform(
                get("/publicaciones")
                        .accept(MediaTypes.HAL_JSON) // <-- negociar HAL
        )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaTypes.HAL_JSON))
                .andExpect(jsonPath("$._links.self.href").exists());
    }
}
