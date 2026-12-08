package com.example.galpones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** La contrasena es opcional: si viene vacia o nula, no se cambia. */
public record PerfilRequest(
        @NotBlank @Size(min = 3, max = 50) String nombre,
        @Size(min = 6, max = 50) String contrasena
) {
}
