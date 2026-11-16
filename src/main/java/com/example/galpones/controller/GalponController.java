package com.example.galpones.controller;

import com.example.galpones.model.Galpon;
import com.example.galpones.repository.GalponRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoints de galpones (CRUD):
 *   GET    /api/galpones        -> lista todos
 *   GET    /api/galpones/{id}   -> uno solo (404 si no existe)
 *   POST   /api/galpones        -> crea uno nuevo
 *   PUT    /api/galpones/{id}   -> actualiza uno existente (404 si no existe)
 *   DELETE /api/galpones/{id}   -> borra uno (404 si no existe)
 */
@RestController
@RequestMapping("/api/galpones")
public class GalponController {

    private final GalponRepository repositorio;

    public GalponController(GalponRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Galpon> listar() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Galpon> obtener(@PathVariable Long id) {
        return repositorio.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Galpon crear(@Valid @RequestBody Galpon galpon) {
        galpon.setId(null); // siempre se crea uno nuevo; el id lo asigna la base de datos
        return repositorio.save(galpon);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Galpon> actualizar(@PathVariable Long id, @Valid @RequestBody Galpon datos) {
        return repositorio.findById(id)
                .map(existente -> {
                    existente.setGranja(datos.getGranja());
                    existente.setNombre(datos.getNombre());
                    existente.setTemperaturaActual(datos.getTemperaturaActual());
                    existente.setHumedadActual(datos.getHumedadActual());
                    // el estado y la fecha se recalculan solos al guardar
                    return ResponseEntity.ok(repositorio.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        if (!repositorio.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repositorio.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
