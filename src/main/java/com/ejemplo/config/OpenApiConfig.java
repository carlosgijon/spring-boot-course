package com.ejemplo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title       = "Spring Course API",
        version     = "1.0",
        description = "API de ejemplo del curso Spring Boot — artistas, álbumes, canciones y géneros",
        contact     = @Contact(name = "Curso Spring Boot")
    ),
    servers = @Server(url = "http://localhost:8081", description = "Desarrollo local")
)
@SecurityScheme(
    name            = "bearerAuth",         // nombre que usarán los @SecurityRequirement
    type            = SecuritySchemeType.HTTP,
    scheme          = "bearer",
    bearerFormat    = "JWT",
    description     = "Introduce el token JWT obtenido de POST /api/auth/login"
)
public class OpenApiConfig {
    // La configuración se hace vía anotaciones — no necesita código adicional
}
