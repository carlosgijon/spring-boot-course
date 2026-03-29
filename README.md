# Spring Boot Course — Proyecto de Ejemplo

Proyecto completo para el curso de Spring Boot con JPA, relaciones, Security, y más.

## Stack
- **Spring Boot 3.2** + **Java 21**
- **Spring Data JPA** + **Hibernate** + **H2** (dev) / **PostgreSQL** (prod)
- **Spring Security** + **JWT** (jjwt)
- **Flyway** (migraciones)
- **Spring Cache** (simple / Redis)
- **Lombok** + **MapStruct**
- **Bean Validation**

## Ejecutar

```bash
# Con H2 en memoria (no requiere nada instalado)
./mvnw spring-boot:run

# Con PostgreSQL
docker run -d --name musicdb -e POSTGRES_PASSWORD=secret -e POSTGRES_DB=musicdb -p 5432:5432 postgres:16
./mvnw spring-boot:run --spring.profiles.active=postgres
```

## Endpoints principales

| Método | URL | Auth | Descripción |
|--------|-----|------|-------------|
| POST | /api/auth/register | Público | Registrar usuario |
| POST | /api/auth/login | Público | Obtener JWT |
| GET | /api/artists | USER | Listar artistas |
| POST | /api/artists | ADMIN | Crear artista |
| GET | /api/artists/{id}/albums | USER | Álbumes de artista |
| POST | /api/artists/{id}/albums | ADMIN | Crear álbum |
| GET | /api/songs/{id} | USER | Detalle de canción |
| POST | /api/songs/{songId}/genres/{genreId} | ADMIN | Asignar género |

## Credenciales de prueba (precargadas)

- **admin / password123** → rol ADMIN
- **user / password123** → rol USER

## Consola H2

Disponible en `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:musicdb`
- User: `sa` / Password: (vacío)

## Tests

```bash
./mvnw test
```
