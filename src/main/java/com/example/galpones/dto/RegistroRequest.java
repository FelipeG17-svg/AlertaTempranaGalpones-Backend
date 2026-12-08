package com.example.galpones.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistroRequest(
        @NotBlank @Size(min = 3, max = 50) String nombre,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6, max = 50) String contrasena
) {
}
