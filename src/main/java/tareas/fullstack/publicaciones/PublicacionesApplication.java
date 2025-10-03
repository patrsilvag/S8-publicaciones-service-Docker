package tareas.fullstack.publicaciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("tareas.fullstack.publicaciones.model")
public class PublicacionesApplication {
    public static void main(String[] args) {
        SpringApplication.run(PublicacionesApplication.class, args);
    }
}
