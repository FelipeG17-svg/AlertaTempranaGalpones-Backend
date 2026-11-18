package com.example.galpones.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;


@Entity
@Table(name = "mediciones")
public class Medicion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Lo asigna el controlador a partir de la URL (/api/galpones/{galponId}/mediciones)
    @Column(nullable = false)
    private Long galponId;

    @DecimalMin(value = "-20.0", message = "La temperatura debe ser al menos -20")
    @DecimalMax(value = "80.0", message = "La temperatura debe ser como máximo 80")
    private double temperatura;

    @DecimalMin(value = "0.0", message = "La humedad debe ser al menos 0")
    @DecimalMax(value = "100.0", message = "La humedad debe ser como máximo 100")
    private double humedad;

    private long fechaHora;

    public Medicion() {
    }

    // Si no viene una fecha, se usa el momento en que se guarda
    @PrePersist
    void asignarFecha() {
        if (fechaHora <= 0) {
            fechaHora = System.currentTimeMillis();
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getGalponId() { return galponId; }
    public void setGalponId(Long galponId) { this.galponId = galponId; }

    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) { this.temperatura = temperatura; }

    public double getHumedad() { return humedad; }
    public void setHumedad(double humedad) { this.humedad = humedad; }

    public long getFechaHora() { return fechaHora; }
    public void setFechaHora(long fechaHora) { this.fechaHora = fechaHora; }
}