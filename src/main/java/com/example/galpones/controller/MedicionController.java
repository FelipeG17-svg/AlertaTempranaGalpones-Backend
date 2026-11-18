package com.example.galpones.controller;

import com.example.galpones.model.Medicion;
import com.example.galpones.repository.GalponRepository;
import com.example.galpones.repository.MedicionRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/galpones/{galponId}/mediciones")
public class MedicionController {

    private final MedicionRepository medicionRepositorio;
    private final GalponRepository galponRepositorio;

    public MedicionController(MedicionRepository medicionRepositorio,
                              GalponRepository galponRepositorio) {
        this.medicionRepositorio = medicionRepositorio;
        this.galponRepositorio = galponRepositorio;
    }

    @GetMapping
    public ResponseEntity<List<Medicion>> listar(@PathVariable Long galponId) {
        if (!galponRepositorio.existsById(galponId)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(medicionRepositorio.findByGalponIdOrderByFechaHoraDesc(galponId));
    }

    @PostMapping
    public ResponseEntity<Medicion> registrar(@PathVariable Long galponId,
                                              @Valid @RequestBody Medicion medicion) {
        return galponRepositorio.findById(galponId)
                .map(galpon -> {
                    medicion.setId(null);              // siempre es una medición nueva
                    medicion.setGalponId(galponId);    // el galpón lo manda la URL
                    Medicion guardada = medicionRepositorio.save(medicion);

                    // la última medición pasa a ser el valor actual del galpón
                    galpon.setTemperaturaActual(medicion.getTemperatura());
                    galpon.setHumedadActual(medicion.getHumedad());
                    galponRepositorio.save(galpon);   // el estado se recalcula solo

                    return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
