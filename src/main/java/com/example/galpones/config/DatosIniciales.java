package com.example.galpones.config;

import com.example.galpones.model.Galpon;
import com.example.galpones.model.Medicion;
import com.example.galpones.repository.GalponRepository;
import com.example.galpones.repository.MedicionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DatosIniciales implements CommandLineRunner {

    private static final long UNA_HORA = 60L * 60L * 1000L;

    // Diferencia con el valor actual en cada una de las 6 mediciones
    private static final double[] DIF_TEMPERATURA = {-1.5, -1.0, -0.6, -0.2, 0.3, 0.0};
    private static final double[] DIF_HUMEDAD = {2.0, 1.5, 1.0, 0.5, 0.2, 0.0};

    private final GalponRepository galponRepositorio;
    private final MedicionRepository medicionRepositorio;

    public DatosIniciales(GalponRepository galponRepositorio,
                          MedicionRepository medicionRepositorio) {
        this.galponRepositorio = galponRepositorio;
        this.medicionRepositorio = medicionRepositorio;
    }

    @Override
    public void run(String... args) {
        if (galponRepositorio.count() == 0) {
            cargarGalpones();
        }
        if (medicionRepositorio.count() == 0) {
            cargarMediciones();
        }
    }

    private void cargarGalpones() {
        galponRepositorio.saveAll(List.of(
                crear("Granja Melipilla", "Galpón 1", 24.5, 62.0),
                crear("Granja Melipilla", "Galpón 2", 29.3, 58.5),
                crear("Granja Melipilla", "Galpón 3", 33.8, 49.0),
                crear("Granja Talagante", "Galpón 1", 26.1, 65.2),
                crear("Granja Talagante", "Galpón 2", 31.0, 54.7),
                crear("Granja Talagante", "Galpón 3", 22.9, 70.3)
        ));
    }

    private void cargarMediciones() {
        long ahora = System.currentTimeMillis();
        List<Medicion> mediciones = new ArrayList<>();
        for (Galpon galpon : galponRepositorio.findAll()) {
            for (int i = 0; i < DIF_TEMPERATURA.length; i++) {
                Medicion m = new Medicion();
                m.setGalponId(galpon.getId());
                m.setTemperatura(redondear(galpon.getTemperaturaActual() + DIF_TEMPERATURA[i]));
                m.setHumedad(redondear(galpon.getHumedadActual() + DIF_HUMEDAD[i]));
                // la primera es de hace 5 horas y la última es de ahora
                m.setFechaHora(ahora - (DIF_TEMPERATURA.length - 1 - i) * UNA_HORA);
                mediciones.add(m);
            }
        }
        medicionRepositorio.saveAll(mediciones);
    }

    private double redondear(double valor) {
        return Math.round(valor * 10.0) / 10.0;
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