package com.ejemplo.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateArtistRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String name;

    @Size(max = 50)
    private String country;

    @Min(value = 1900, message = "Año debe ser mayor a 1900")
    @Max(value = 2030, message = "Año inválido")
    private Integer formedYear;
}
