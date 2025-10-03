# publicaciones-service

Microservicio Spring Boot 3.5.5 + Oracle 19c para gestionar **PUBLICACION**, **COMENTARIO** y **CALIFICACION**.

## Requisitos
- JDK 17
- Maven 3.9+
- Oracle 19c/21c con las tablas creadas (ver scripts SQL)
- Usuario y contraseña válidos

## Configuración
Edita `src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/ORCLPDB1
spring.datasource.username=PUBLICACIONES
spring.datasource.password=PUBLICACIONES
```

## Compilación y ejecución
```bash
mvn spring-boot:run
```

La API queda bajo `/api` (puerto 8080 por defecto).

## Endpoints (principales)
- `GET /api/publicaciones?page=0&size=20`
- `GET /api/publicaciones/{id}`
- `POST /api/publicaciones`
- `PUT /api/publicaciones/{id}`
- `DELETE /api/publicaciones/{id}`

- `GET /api/comentarios/publicacion/{publicacionId}`
- `GET /api/comentarios/{id}`
- `POST /api/comentarios`
- `PUT /api/comentarios/{id}`
- `DELETE /api/comentarios/{id}`

- `GET /api/calificaciones/publicacion/{publicacionId}`
- `GET /api/calificaciones/{id}`
- `POST /api/calificaciones`
- `PUT /api/calificaciones/{id}`
- `DELETE /api/calificaciones/{id}`

## Validaciones DTO
- PUBLICACION: titulo (<=200), creador (<=100), contenido (no vacío), fecha (no nula)
- COMENTARIO: publicacionId (no nulo), usuario (<=100), texto (no vacío), fecha (no nula)
- CALIFICACION: publicacionId, puntuacion (1..5), usuario (<=100), fecha

## Notas
- Se confía en el `ON DELETE CASCADE` del esquema para eliminar comentarios/calificaciones al borrar una publicación.
- Manejador global de excepciones para *404*, *409* y validaciones.
