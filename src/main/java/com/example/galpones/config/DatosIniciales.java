package com.example.galpones.config;

import com.example.galpones.model.Galpon;
import com.example.galpones.repository.GalponRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DatosIniciales implements CommandLineRunner {

    private final GalponRepository repositorio;

    public DatosIniciales(GalponRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void run(String... args) {
        if (repositorio.count() > 0) {
            return;
        }
        repositorio.saveAll(List.of(
                crear("Granja Melipilla", "Galpón 1", 24.5, 62.0),
                crear("Granja Melipilla", "Galpón 2", 29.3, 58.5),
                crear("Granja Melipilla", "Galpón 3", 33.8, 49.0),
                crear("Granja Talagante", "Galpón 1", 26.1, 65.2),
                crear("Granja Talagante", "Galpón 2", 31.0, 54.7),
                crear("Granja Talagante", "Galpón 3", 22.9, 70.3)
        ));
    }

    private Galpon crear(String granja, String nombre, double temperatura, double humedad) {
        Galpon galpon = new Galpon();
        galpon.setGranja(granja);
        galpon.setNombre(nombre);
        galpon.setTemperaturaActual(temperatura);
        galpon.setHumedadActual(humedad);
        return galpon;
    }
}
