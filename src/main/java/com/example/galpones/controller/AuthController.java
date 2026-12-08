package com.example.galpones.controller;

import com.example.galpones.dto.LoginRequest;
import com.example.galpones.dto.RecuperarRequest;
import com.example.galpones.dto.RegistroRequest;
import com.example.galpones.dto.UsuarioRespuesta;
import com.example.galpones.model.Rol;
import com.example.galpones.model.Usuario;
import com.example.galpones.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.SecureRandom;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final String CARACTERES = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789";

    private final UsuarioRepository repositorio;
    private final PasswordEncoder codificador;
    private final SecureRandom azar = new SecureRandom();

    public AuthController(UsuarioRepository repositorio, PasswordEncoder codificador) {
        this.repositorio = repositorio;
        this.codificador = codificador;
    }

    // Todo usuario que se registra por su cuenta entra como OPERARIO.
    // Solo un administrador puede cambiarle el rol despues.
    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@Valid @RequestBody RegistroRequest datos) {
        String email = datos.email().trim().toLowerCase();
        if (repositorio.existsByEmail(email)) {
            return ResponseEntity.status(409).body(Map.of("mensaje", "Ese correo ya esta registrado"));
        }
        Usuario nuevo = new Usuario(
                datos.nombre().trim(),
                email,
                codificador.encode(datos.contrasena()),
                Rol.OPERARIO);
        return ResponseEntity.status(201).body(UsuarioRespuesta.de(repositorio.save(nuevo)));
    }

    @PostMapping("/login")
    public ResponseEntity<?> iniciarSesion(@Valid @RequestBody LoginRequest datos) {
        Optional<Usuario> encontrado = repositorio.findByEmail(datos.email().trim().toLowerCase());
        if (encontrado.isPresent()
                && codificador.matches(datos.contrasena(), encontrado.get().getContrasena())) {
            return ResponseEntity.ok(UsuarioRespuesta.de(encontrado.get()));
        }
        return ResponseEntity.status(401).body(Map.of("mensaje", "Correo o contrasena incorrectos"));
    }

    // Genera una contrasena temporal. En un sistema real se enviaria por correo;
    // aqui se devuelve en la respuesta para poder demostrar el flujo.
    @PostMapping("/recuperar")
    public ResponseEntity<?> recuperar(@Valid @RequestBody RecuperarRequest datos) {
        Optional<Usuario> encontrado = repositorio.findByEmail(datos.email().trim().toLowerCase());
        if (encontrado.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("mensaje", "No existe una cuenta con ese correo"));
        }
        String temporal = generarTemporal(8);
        Usuario usuario = encontrado.get();
        usuario.setContrasena(codificador.encode(temporal));
        repositorio.save(usuario);
        return ResponseEntity.ok(Map.of(
                "mensaje", "Contrasena temporal generada",
                "contrasenaTemporal", temporal));
    }

    private String generarTemporal(int largo) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < largo; i++) {
            sb.append(CARACTERES.charAt(azar.nextInt(CARACTERES.length())));
        }
        return sb.toString();
    }
}
