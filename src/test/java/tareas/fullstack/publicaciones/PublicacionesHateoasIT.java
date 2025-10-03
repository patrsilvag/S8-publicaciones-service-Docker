package tareas.fullstack.publicaciones;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PublicacionesHateoasIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listado_incluye_links_hateoas() throws Exception {
        mockMvc.perform(get("/publicaciones")) // ajusta la ruta si difiere
                .andExpect(status().isOk())
                // valida que exista el enlace self a nivel raíz del CollectionModel
                .andExpect(jsonPath("$._links.self.href").exists());
    }
}
