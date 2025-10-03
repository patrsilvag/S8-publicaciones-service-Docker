package tareas.fullstack.publicaciones.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

// Controlador simple que muestra un mensaje de bienvenida y lista de endpoints
@RestController
public class HomeController {

    // Con context-path '/api', responde en: GET http://localhost:8082/
    @GetMapping({ "/" })
    public Map<String, Object> home() {
        return Map.of(
                "name", "publicaciones-service",
                "description", "Micorservicio Crud, Base de dato, Docker, test.",
                "endpoints", List.of(
                        "/api/publicaciones",
                        "/api/comentarios",
                        "/api/calificaciones"));
    }
}
