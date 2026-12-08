package com.example.galpones.controller;

import com.example.galpones.dto.PerfilRequest;
import com.example.galpones.dto.UsuarioRespuesta;
import com.example.galpones.model.Rol;
import com.example.galpones.model.Usuario;
import com.example.galpones.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioRepository repositorio;
    private final PasswordEncoder codificador;

    public UsuarioController(UsuarioRepository repositorio, PasswordEncoder codificador) {
        this.repositorio = repositorio;
        this.codificador = codificador;
    }

    // Lista de usuarios: solo para quien tenga un rol que pueda gestionar usuarios.
    // El solicitante se identifica con el encabezado X-Usuario-Id (sin tokens por ahora).
    @GetMapping
    public ResponseEntity<?> listar(@RequestHeader("X-Usuario-Id") Long solicitanteId) {
        if (!puedeGestionarUsuarios(solicitanteId)) {
            return ResponseEntity.status(403).body(Map.of("mensaje", "No tienes permiso para ver usuarios"));
        }
        return ResponseEntity.ok(repositorio.findAll().stream().map(UsuarioRespuesta::de).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioRespuesta> obtener(@PathVariable Long id) {
        return repositorio.findById(id)
                .map(u -> ResponseEntity.ok(UsuarioRespuesta.de(u)))
                .orElse(ResponseEntity.notFound().build());
    }

    // Modificacion de perfil: nombre y, opcionalmente, nueva contrasena
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioRespuesta> actualizarPerfil(@PathVariable Long id,
                                                             @Valid @RequestBody PerfilRequest datos) {
        return repositorio.findById(id).map(usuario -> {
            usuario.setNombre(datos.nombre().trim());
            if (datos.contrasena() != null && !datos.contrasena().isBlank()) {
                usuario.setContrasena(codificador.encode(datos.contrasena()));
            }
            return ResponseEntity.ok(UsuarioRespuesta.de(repositorio.save(usuario)));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Cambiar el rol de un usuario: solo administradores
    @PutMapping("/{id}/rol")
    public ResponseEntity<?> cambiarRol(@PathVariable Long id,
                                        @RequestParam Rol rol,
                                        @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        if (!puedeGestionarUsuarios(solicitanteId)) {
            return ResponseEntity.status(403).body(Map.of("mensaje", "No tienes permiso para cambiar roles"));
        }
        return repositorio.findById(id).<ResponseEntity<?>>map(usuario -> {
            usuario.setRol(rol);
            return ResponseEntity.ok(UsuarioRespuesta.de(repositorio.save(usuario)));
        }).orElse(ResponseEntity.notFound().build());
    }

    private boolean puedeGestionarUsuarios(Long solicitanteId) {
        Usuario solicitante = repositorio.findById(solicitanteId).orElse(null);
        return solicitante != null && solicitante.getRol().puedeGestionarUsuarios();
    }
}
