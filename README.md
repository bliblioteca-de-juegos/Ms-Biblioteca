# Ms-Biblioteca

Microservicio encargado de administrar los juegos que pertenecen a la biblioteca personal de un usuario.

## Responsabilidad

- Agregar un juego a la biblioteca.
- Consultar biblioteca completa.
- Consultar juegos por usuario.
- Verificar si un usuario posee un juego.
- Eliminar elementos de biblioteca.
- Validar existencia de usuario y juego.

## Datos tecnicos

| Item | Valor |
| --- | --- |
| Puerto | `8089` |
| Base de datos | `biblioteca_db` |
| Ruta base | `/api/v2/biblioteca` |
| Swagger | `http://localhost:8089/doc/swagger-ui.html` |
| Eureka name | `ms-biblioteca` |

## Endpoints principales

- `GET /api/v2/biblioteca`
- `GET /api/v2/biblioteca/{id}`
- `GET /api/v2/biblioteca/usuario/{usuarioId}`
- `GET /api/v2/biblioteca/usuario/{usuarioId}/juego/{juegoId}`
- `POST /api/v2/biblioteca`
- `DELETE /api/v2/biblioteca/{id}`
- `DELETE /api/v2/biblioteca/usuario/{usuarioId}`

## Comunicacion

- Usa Feign Client para consultar juegos en `ms-juegos`.
- Usa WebClient para consultar usuarios en `ms-usuario`.
- Se registra en Eureka.

## Ejecucion local

```bash
./mvnw spring-boot:run
```

## Ejecucion con Docker

Desde la repo `Infraestructura`:

```bash
docker compose up -d --build ms-biblioteca
```

