package com.example.galpones.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name = "galpones")
public class Galpon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La granja es obligatoria")
    private String granja;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private double temperaturaActual;

    private double humedadActual;

    private long ultimaActualizacion;

    @Enumerated(EnumType.STRING)
    private EstadoGalpon estado;

    public Galpon() {
    }

    @PrePersist
    @PreUpdate
    void actualizarCalculados() {
        this.estado = EstadoGalpon.desdeTemperatura(this.temperaturaActual);
        this.ultimaActualizacion = System.currentTimeMillis();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getGranja() { return granja; }
    public void setGranja(String granja) { this.granja = granja; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getTemperaturaActual() { return temperaturaActual; }
    public void setTemperaturaActual(double temperaturaActual) { this.temperaturaActual = temperaturaActual; }

    public double getHumedadActual() { return humedadActual; }
    public void setHumedadActual(double humedadActual) { this.humedadActual = humedadActual; }

    public long getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(long ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }

    public EstadoGalpon getEstado() { return estado; }
    public void setEstado(EstadoGalpon estado) { this.estado = estado; }
}
