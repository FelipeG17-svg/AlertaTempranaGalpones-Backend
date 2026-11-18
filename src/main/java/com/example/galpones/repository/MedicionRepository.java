package com.example.galpones.repository;

import com.example.galpones.model.Medicion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicionRepository extends JpaRepository<Medicion, Long> {

    List<Medicion> findByGalponIdOrderByFechaHoraDesc(Long galponId);
}
