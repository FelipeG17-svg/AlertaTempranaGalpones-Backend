package com.example.galpones.dto;

import com.example.galpones.model.Rol;
import com.example.galpones.model.Usuario;

/** Lo que el servidor devuelve de un usuario: nunca incluye la contrasena. */
public record UsuarioRespuesta(Long id, String nombre, String email, Rol rol) {

    public static UsuarioRespuesta de(Usuario u) {
        return new UsuarioRespuesta(u.getId(), u.getNombre(), u.getEmail(), u.getRol());
    }
}
